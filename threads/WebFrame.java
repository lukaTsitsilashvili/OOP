
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class WebFrame extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JPanel panel;
    private JButton stop, singleFetch, concurrentFetch;
    private final int textFieldSize =4;
    private JTextField count;
    private JLabel runningLabel, completedLabel, elapsedLabel;
    private JProgressBar progressBar;
    private int  running, completed;
    private long start;
    private Semaphore sem;
    private Launcher launcher;
    private ArrayList<WebWorker> workers;
    private String urlFile = "links.txt";

    private class Launcher extends Thread{
        @Override
        public void run() {

            increaseThreads();
            for(int i = 0; i < model.getRowCount(); i++){
                if(isInterrupted()) break;

                try{
                    sem.acquire();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
                synchronized(WebFrame.this){

                    if(isInterrupted()){
                        sem.release();
                        break;
                    }

                    String url = (String) model.getValueAt(i, 0);
                    WebWorker worker = new WebWorker(url, i, WebFrame.this);
                    workers.add(worker);
                    worker.start();

                }
            }
            decreaseThreads();
        }
    }

    public synchronized void increaseThreads() {
        running++;
        int temp = running;
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                runningLabel.setText("Running: " + temp);
            }
        });
    }

    public synchronized void decreaseThreads(){
        running--;
        int temp = running;
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                runningLabel.setText("Running: " + temp);
            }
        });

        if(running == 0){
            long elapsedTime = System.currentTimeMillis() - start;
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    elapsedLabel.setText("Elapsed: " + elapsedTime+ "ms");
                    changeButtons1();
                }
            });
        }

    }

    public synchronized void increaseCompleted(){
        completed++;
        int temp = completed;
        SwingUtilities.invokeLater(new Runnable() {
            public void run(){
                completedLabel.setText("Completed: " + temp);
                progressBar.setValue(temp);
            }
        });
    }

    public WebFrame(){
        super("Web Loader");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        createTable();
        createButtons();
        createLabels();
        panel.add(stop);
        changeButtons1();

        add(panel);
        pack();
        setVisible(true);

        loadfile(urlFile);
        addActionListeners();


    }

    private void createTable(){
        model = new DefaultTableModel(new String[]{"url", "status"}, 0);
        table = new JTable(model);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        JScrollPane scrollpane = new JScrollPane(table);
        scrollpane.setPreferredSize(new Dimension(600, 300));
        panel.add(scrollpane);
    }

    private void createButtons(){
        singleFetch = new JButton("Single Thread Fetch");
        concurrentFetch= new JButton("Concurrent Fetch");
        stop = new JButton("Stop");
        count = new JTextField("1", textFieldSize);
        count.setMaximumSize(count.getPreferredSize());
        panel.add(singleFetch);
        panel.add(concurrentFetch);
        panel.add(count);
    }

    private void createLabels(){
        runningLabel = new JLabel("Running: 0");
        completedLabel = new JLabel("Completed: 0");
        elapsedLabel = new JLabel("Elapsed: ");
        progressBar = new JProgressBar();
        panel.add(runningLabel);
        panel.add(completedLabel);
        panel.add(elapsedLabel);
        panel.add(progressBar);
    }

    private void changeButtons1(){
        singleFetch.setEnabled(true);
        concurrentFetch.setEnabled(true);
        stop.setEnabled(false);
        progressBar.setValue(0);
    }

    private void changeButtons2(){
        singleFetch.setEnabled(false);
        concurrentFetch.setEnabled(false);
        stop.setEnabled(true);
        progressBar.setValue(0);
        progressBar.setMaximum(model.getRowCount());
        runningLabel.setText("Running: 0");
        completedLabel.setText("Completed: 0");
        elapsedLabel.setText("Elapsed: ");
        for(int i = 0; i < model.getRowCount(); i++){
            model.setValueAt("", i, 1);
        }
    }

    private void loadfile(String file){
        try{
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            String line;
            while( (line = br.readLine()) != null){
                model.addRow(new Object[]{line, ""});
            }
            br.close();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    private void addActionListeners(){
        singleFetch.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                startFetch(1);
            }
        });

        concurrentFetch.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                int max = Integer.parseInt(count.getText());
                startFetch(max);
            }
        });

        stop.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                synchronized(WebFrame.this) {
                    launcher.interrupt();
                    for (WebWorker w : workers) {
                        w.interrupt();
                    }
                }
            }
        });
    }

    private void startFetch(int max){
        running  = 0;
        completed = 0;
        start = System.currentTimeMillis();

        changeButtons2();

        sem = new Semaphore(max);
        workers = new ArrayList<>();
        launcher = new Launcher();
        launcher.start();


    }


    public void setStatus(int row, String status){
        model.setValueAt(status, row, 1);
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new WebFrame();
            }
        });
    }

    public void releaseSemaphore(){
        sem.release();
    }

}
