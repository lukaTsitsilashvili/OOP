import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.*;

import java.awt.*;
import java.awt.event.*;


 public class SudokuFrame extends JFrame {


     private JTextArea puzzle;
     private JTextArea solution;
     private JButton check;
     private JCheckBox autoCheck;
    /**
     * Initializes the SudokuFrame sets up the layout component and event listeners.
    */
	public SudokuFrame() {
		super("Sudoku Solver");


        setLayout(new BorderLayout(4, 4));
        addCenter();
        addBottom();

		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		pack();
        addActionListeners();
		setVisible(true);
	}

     /**
      * adds puzzle area and the solution area to the center and east regions of the frame.
      */

    private void addCenter() {

        puzzle = new JTextArea(15, 20);
        puzzle.setBorder(new TitledBorder("Puzzle"));
        add(puzzle, BorderLayout.CENTER);

        solution = new JTextArea(15, 20);
        solution.setBorder(new TitledBorder("Solution"));
        solution.setEditable(false);
        add(solution, BorderLayout.EAST);
    }


     /**
      * adds controls("Check" button, "Auto Check" checkbox ) at the bottom of the frame using Box.
      */
    private void addBottom() {
        Box controls = Box.createHorizontalBox();

        check = new JButton("Check");
        autoCheck = new JCheckBox("Auto Check", true);

        controls.add(check);
        controls.add(autoCheck);
        controls.add(Box.createHorizontalGlue());

        add(controls, BorderLayout.SOUTH);
    }


    /**
    * Attaches ActionListeners to the Check button and DocumentListener to the puzzle area.
    */
    private void addActionListeners() {

        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {addSolution();}
        });



        puzzle.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {handleUpdate();}
            @Override
            public void removeUpdate(DocumentEvent e) {handleUpdate();}
            @Override
            public void changedUpdate(DocumentEvent e) {handleUpdate();}

            private void handleUpdate() {
                if (autoCheck.isSelected()) {
                    addSolution();
                }
            }
        });
    }

     /**
      * Reads the puzzle from the screen and tries to solve it.
      * If successful it shows the solution, the number of solutions,
      * and how long it took. If the puzzle is typed incorrectly it shows Error.
      *
      */
        private void addSolution() {
            String res = "";

            try{
                Sudoku currGame = new Sudoku(Sudoku.textToGrid(puzzle.getText()));
                int sol = currGame.solve();
                if(sol!=0){
                    res = currGame.getSolutionText() + "\n";
                    res += "solutions: " +sol + "\n";
                    res += "elapsed: " + currGame.getElapsed() + "ms\n";
                }
            }catch(Exception e){
                res = "Error";
            }
            solution.setText(res);
        }

	public static void main(String[] args) {
		// GUI Look And Feel
		// Do this incantation at the start of main() to tell Swing
		// to use the GUI LookAndFeel of the native platform. It's ok
		// to ignore the exception.
		try {
			UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
		} catch (Exception ignored) { }
		
		SudokuFrame frame = new SudokuFrame();
	}

}
