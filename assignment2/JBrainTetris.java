import javax.swing.*;
import java.awt.*;

public class JBrainTetris extends JTetris{
    private Brain brain;
    private Brain.Move move;
    private JCheckBox brainMode;
    private JSlider adversary;
    private JLabel status;




    JBrainTetris(int pixels) {
        super(pixels);
        brain = new DefaultBrain();
    }
    @Override
    public JComponent createControlPanel() {
        JPanel panel =  (JPanel) super.createControlPanel();

       ;
        brainMode = new JCheckBox("Brain");
        panel.add(brainMode);

        JPanel  little = new JPanel();
        little.add(new JLabel("Adversary:"));
        adversary = new JSlider(0, 100, 0);
        adversary.setPreferredSize(new Dimension(100,15));
        little.add(adversary);
        status = new JLabel("Ok");
        little.add(status);
        little.setLayout(new BoxLayout(little, BoxLayout.Y_AXIS));
        panel.add(little);

        return panel;
    }

public void tick(int verb){
    if(verb==DOWN && brainMode.isSelected()) {
        if (newPiece != null) {
            board.undo();
            move = brain.bestMove(board, currentPiece, board.getHeight(), move);
            newPiece = null;

        }
        if (move != null) {
            if (!currentPiece.equals(move.piece)) {
                super.tick(ROTATE);
            }
            if (currentX < move.x) {
                super.tick(RIGHT);
            } else if (currentX > move.x) {
                super.tick(LEFT);
            }
        }


    }
    super.tick(verb);
}

    public Piece pickNextPiece() {
        int adValue = adversary.getValue();
        int n = (int)(random.nextDouble() *100);

        Piece p = super.pickNextPiece();
        Piece worstPiece = null;
        if(n<adValue) {
            status.setText("*OK*");
            Piece[] pieces = Piece.getPieces();
            double worstScore = Double.MIN_VALUE;
            for(Piece piece : pieces) {
                Brain.Move move = brain.bestMove(board,piece,HEIGHT,null);
                if(move ==null){
                    worstPiece = piece;
                    break;
                }
                if(worstScore< move.score) {
                    worstPiece = piece;
                    worstScore = move.score;
                }
            }
            return worstPiece!=null?worstPiece:p;

        }
            status.setText("OK");
            return p;

    }




    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }
        JBrainTetris jt = new JBrainTetris(16);
        JFrame frame = JTetris.createFrame(jt);
        frame.setVisible(true);
    }
}
