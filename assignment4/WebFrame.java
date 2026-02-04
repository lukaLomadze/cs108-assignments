import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class WebFrame extends JFrame {
    private JButton stf, cf, stop;
    private JTextField tf;
    private JProgressBar pb;
    private JTable table;
    private JLabel runing,completed,elapsed;
    private DefaultTableModel model;
    private JPanel panel;
    private Launcher launcher;
    private long startTime;
    private long endTime;
    private AtomicInteger runcnt;
    private AtomicInteger comcnt;


    public WebFrame(String file) {
        super("WebLoader");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLayout(new BorderLayout());
        initGUI(file);
        runcnt = new AtomicInteger(0);
        comcnt = new AtomicInteger(0);
        addListeners();


    }



    private void initGUI(String file) {
        stf = new JButton("Single Thread Fetch");
        cf = new JButton("Concurrent Fetch");
        stop = new JButton("Stop");
        stop.setEnabled(false);
        tf = new JTextField(1);
        tf.setMaximumSize(new Dimension(100, 30));

        runing = new JLabel("Runing : 0");
        completed = new JLabel("Completed : 0");
        elapsed = new JLabel("Elapsed : 0");


        model = new DefaultTableModel(new String[] { "url", "status"}, 0);
        table = new JTable(model);
        table.setEnabled(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollpane = new JScrollPane(table);
        scrollpane.setPreferredSize(new Dimension(600,300));
        initTable(file);
        add(scrollpane, BorderLayout.CENTER);

        pb = new JProgressBar(0, model.getRowCount());
        pb.setValue(0);
        pb.setStringPainted(true);


        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(stf);
        panel.add(cf);
        panel.add(tf);
        panel.add(runing);
        panel.add(completed);
        panel.add(elapsed);
        panel.add(pb);
        panel.add(stop);
        add(panel, BorderLayout.SOUTH);
        setVisible(true);

    }

    private void initTable(String file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while (true) {
                line = reader.readLine();
                if (line == null) break;
                model.addRow(new String[]{line, ""});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addListeners() {
        stf.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                reset();
                launcher= new Launcher(1);
                launcher.start();
            }
        });

        cf.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int n =1;
                try {
                    n = Integer.parseInt(tf.getText());
                }catch (Exception e1) {
                    System.out.println(e1.getMessage());
                }
                n = Math.max(n,1);
                reset();
                launcher= new Launcher(n);
                launcher.start();
            }
        });

        stop.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                stop.setEnabled(false);
                stf.setEnabled(true);
                cf.setEnabled(true);
                endTime=System.currentTimeMillis();
                synchronized (launcher){
                    launcher.stopWorkers();
                    launcher.interrupt();
                }
                SwingUtilities.invokeLater(()->{
                   elapsed.setText("Elapsed : "+(endTime-startTime)+"ms");
                });
            }
        });




    }
    private void reset() {
        runcnt.set(0);
        comcnt.set(0);
        runing.setText("Runing : 0");
        completed.setText("Completed : 0");
        elapsed.setText("Elapsed : 0");
        stop.setEnabled(true);
        stf.setEnabled(false);
        cf.setEnabled(false);
        pb.setValue(0);

        for(int i =0;i<table.getRowCount();i++){
            model.setValueAt("",i,1);
        }

    }







    public static void main(String[] args) {
        WebFrame frame = new WebFrame("links.txt");
    }







    public class Launcher extends Thread {
        private Semaphore sem;
        private ArrayList<WebWorker> workers;


        public Launcher(int n) {
            sem = new Semaphore(n);
            workers=new ArrayList<>();
        }

        public void update(String res, int rowInd) {
            sem.release();
            endTime = System.currentTimeMillis();
            model.setValueAt(res,rowInd,1);
            runcnt.decrementAndGet();
            comcnt.incrementAndGet();

            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    updateBoard();
                }
            });
        }
        private void updateBoard(){
            SwingUtilities.invokeLater(()->
            {
                runing.setText("Runing : " + runcnt.get());
                completed.setText("Completed : " + comcnt.get());
                elapsed.setText("Elapsed : " + (endTime - startTime));
                pb.setValue(comcnt.get());
            });
        }


        public void stopWorkers() {
            for(WebWorker w : workers){
                if(w.isAlive())w.interrupt();
            }
        }
        private void launchWorkers() {

            for (int i =0;i<model.getRowCount();i++){
                try {
                    sem.acquire();
                    runcnt.incrementAndGet();
                    WebWorker w = new WebWorker(model.getValueAt(i,0).toString(),i,this);
                    runing.setText("Runing : " + runcnt.get());
                    workers.add(w);
                    w.start();
                }catch (InterruptedException e) {
                    return;
                }
            }

          for(WebWorker w : workers){
              try {
                  if(w.isAlive())w.join();
              }catch (Exception e) {

                  return;
              }

          }
        }

        public void run() {
            reset();
            startTime = System.currentTimeMillis();
            runcnt.incrementAndGet();
            runing.setText("Runing : "+runcnt.get());
            launchWorkers();
            endTime = System.currentTimeMillis();
            SwingUtilities.invokeLater(()->{
               stf.setEnabled(true);
               cf.setEnabled(true);
               stop.setEnabled(false);
               pb.setValue(0);
            });
            runcnt.decrementAndGet();
            updateBoard();





        }



    }





}
