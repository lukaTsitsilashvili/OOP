// JCount.java

/*
 Basic GUI/Threading exercise.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JCount extends JPanel {


    private final int sleep = 100;
    private final int iterations = 10000;
    private JTextField textField;
    private JLabel count;
    private JButton start;
    private JButton stop;
    private Worker worker;
	public JCount() {
		// Set the JCount to use Box layout
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        addComponents();
        addActionListeners();
	}

    private void addComponents() {
        textField = new JTextField("", 10);
        count = new JLabel("0");
        start = new JButton("Start");
        stop = new JButton("Stop");
        add(textField);
        add(count);
        add(start);
        add(stop);
        add(Box.createRigidArea(new Dimension(0, 40)));
    }

    private void addActionListeners() {
        start.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(worker != null && worker.isAlive()) {
                    worker.interrupt();
                }
                int newNum =  Integer.parseInt(textField.getText());
                worker = new Worker(newNum);
                worker.start();
            }
        });

        stop.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(worker != null && worker.isAlive()) {
                    worker.interrupt();
                }
            }
        });
    }



    private class Worker extends Thread {
        private final int num;
        public Worker(int num) {
            this.num = num;
        }

        @Override
        public void run() {
            for(int i = 0; i <= num; i++) {
                if(isInterrupted()) break;

                if(i%iterations == 0 || i == num) {
                    try {
                        Thread.sleep(sleep);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        break;
                    }

                    int temp = i;
                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            count.setText(Integer.toString(temp));
                        }
                    });
                }


            }
        }
    }



    private static void createAndShowGUI() {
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

	static public void main(String[] args)  {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
	}
}

