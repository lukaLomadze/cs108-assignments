// JCount.java

/*
 Basic GUI/Threading exercise.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JCount extends JPanel {

	private JTextField tf;
	private JLabel l;
	private JButton start;
	private JButton stop;
	private Counter counter;

	private class Counter extends Thread{
		private int num;
		public Counter(int num){
			this.num = Math.min(num, 100000000);
		}

		public void run(){
			for(int i = 0 ; i <= num ; i++){
				if(Thread.currentThread().isInterrupted()) break;
				if(i%10000 ==0) {
                    try {
                        Thread.sleep(100);

                    } catch (InterruptedException e) {
                     return;
                    }
					int finalI = i;
					SwingUtilities.invokeLater(()-> l.setText(""+ finalI));

                }
			}
		}

	}

	public JCount() {
		// Set the JCount to use Box layout
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		setSize(new Dimension(300,300));
		tf = new JTextField("1000000",1);
		l = new JLabel("0");
		start = new JButton("Start");
		stop = new JButton("Stop");

		start.addActionListener(e -> startCounter());
		stop.addActionListener(e->stopCounter());
		add(tf);
		add(l);
		add(start);
		add(stop);
		add(Box.createRigidArea(new Dimension(0,40)));

	}
	private void  stopCounter(){
		if(counter!=null && counter.isAlive()){
			counter.interrupt();
		}

	}
	private void  startCounter(){
		stopCounter();
		int num=0;
		try {
			num = Integer.parseInt(tf.getText());
		}catch (NumberFormatException e){
			l.setText("0");
			return;
		}
		counter = new Counter(num);
		counter.start();



	}


	public static void createAndShowGUI() {
		JFrame frame = new JFrame("The Count");
		frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

		frame.add(new JCount());
		frame.add(new JCount());
		frame.add(new JCount());
		frame.add(new JCount());

		frame.pack();
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);


	}


	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				createAndShowGUI();
			}
		});

}
}

