import java.awt.*;
import javax.swing.*;

public class JBrainTetris extends JTetris{

    private DefaultBrain brain;
    private JCheckBox brainMode;
    private int count;
    private Brain.Move move;
    private JSlider adversary;
    private JLabel ok;

    public static void main(String[] args){
        JBrainTetris tetris = new JBrainTetris(30);
        JFrame frame = JBrainTetris.createFrame(tetris);
        frame.setVisible(true);
    }

    JBrainTetris(int width){
        super(width);
        brain = new DefaultBrain();
    }

    @Override
    public JComponent createControlPanel() {
        JComponent panel = super.createControlPanel();
        panel.add(new JLabel("Brain"));
        brainMode = new JCheckBox("Brain active");
        panel.add(brainMode);

        JPanel little = new JPanel();
        little.add(new JLabel("Adversary:"));
        adversary = new JSlider(0, 100, 0);
        adversary.setPreferredSize(new Dimension(100,15));
        little.add(adversary);

        ok = new JLabel("OK");
        little.add(ok);
        panel.add(little);
        return panel;
    }

    @Override
    public void tick(int verb){
        if(brainMode.isSelected() &&  verb == DOWN){
            if(count != super.count){
                board.undo();
                count = super.count;
                move= brain.bestMove(board, currentPiece, board.getHeight(), move);
            }

            if(move != null){
                if (!currentPiece.equals(move.piece)) {
                    super.tick(ROTATE);
                }else if (currentX != move.x) {
                    super.tick(currentX < move.x ? RIGHT : LEFT);
                }
            }
        }
        super.tick(verb);
    }

    @Override
    public Piece pickNextPiece(){
        int rand = random.nextInt(100);
        if(adversary.getValue() <= rand){
            ok.setText("ok");
            return super.pickNextPiece();
        }

        return pickBestPiece();
    }

    private Piece pickBestPiece(){
        Piece ans = pieces[0];
        Brain.Move tempMove;
        double max = 0;
        for (Piece piece : pieces) {
            tempMove = brain.bestMove(board, piece, board.getHeight(), move);
            if (tempMove != null && tempMove.score > max) {
                max = move.score;
                ans = piece;
            }
        }
        ok.setText("*ok*");

        return ans;
    }
}
