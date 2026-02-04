import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;


public class SudokuFrame extends JFrame implements ActionListener {

    private JTextArea input;
    private JTextArea output;
    private JButton check;
    private JCheckBox autoCheck;

    public SudokuFrame() {
        super("Sudoku Solver");
        setLayout((new BorderLayout(4, 4)));

        initializeFrame();


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    private void initializeFrame() {
        input = new JTextArea(15, 20);
        input.setBorder(new TitledBorder("Puzzle"));
        input.setLineWrap(true);
        //input.setWrapStyleWord(true);
        input.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                if (autoCheck.isSelected()) solveSudoku();
            }

            public void removeUpdate(DocumentEvent e) {
                if (autoCheck.isSelected()) solveSudoku();
            }

            public void changedUpdate(DocumentEvent e) {
                if (autoCheck.isSelected()) solveSudoku();
            }


        });


        output = new JTextArea(15, 20);
        output.setBorder(new TitledBorder("Solution"));
        output.setEditable(false);
        output.setLineWrap(true);
        //output.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(output);


        Box box = Box.createHorizontalBox();

        check = new JButton("Check");
        check.addActionListener(this);
        autoCheck = new JCheckBox("Auto Check");
        autoCheck.setSelected(true);
        box.add(check);
        box.add(autoCheck);
        box.setBorder(BorderFactory.createEmptyBorder(5, 5, 10, 5));

        add(input, BorderLayout.CENTER);
        //add(output, BorderLayout.EAST);
        add(box, BorderLayout.SOUTH);
        add(scroll, BorderLayout.EAST);
    }


    public static void main(String[] args) {
        // GUI Look And Feel
        // Do this incantation at the start of main() to tell Swing
        // to use the GUI LookAndFeel of the native platform. It's ok
        // to ignore the exception.
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SudokuFrame frame = new SudokuFrame();

    }

    private void solveSudoku() {
        output.setText("");
        try {
            Sudoku sudoku = new Sudoku(input.getText().trim());
            int result = sudoku.solve();
            if (result > 0) {
                String sb = sudoku.getSolutionText() +
                        "\n" +
                        "Solutions :" + result + "\n" +
                        "Elapsed : " + sudoku.getElapsed() + "ms \n";
                output.setText(sb);
            } else {
                output.setText("No solution found");
            }
        } catch (Exception ex) {
            output.setText("Parsing problem");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == check) {
            solveSudoku();
        }
    }
}
