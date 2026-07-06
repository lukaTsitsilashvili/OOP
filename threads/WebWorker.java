import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Semaphore;
import javax.swing.*;

public class WebWorker extends Thread {

    private String urlString;
    private int row;
    private WebFrame webFrame;
    private String status = "";


    public WebWorker(String urlString, int row, WebFrame webframe) {
        this.urlString = urlString;
        this.row = row;
        this.webFrame = webframe;
    }

    @Override
    public void run() {
        webFrame.increaseThreads();
        download();
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                webFrame.setStatus(row, status);
            }
        });
        webFrame.decreaseThreads();
        webFrame.increaseCompleted();
        webFrame.releaseSemaphore();
    }


    private void download() {
        InputStream input = null;
        StringBuilder contents = null;
        long start =  System.currentTimeMillis();
        try {
            URL url = new URL(urlString);
            URLConnection connection = url.openConnection();

            // Set connect() to throw an IOException
            // if connection does not succeed in this many msecs.
            connection.setConnectTimeout(5000);

            connection.connect();
            input = connection.getInputStream();

            BufferedReader reader = new BufferedReader(new InputStreamReader(input));

            char[] array = new char[1000];
            int len;
            contents = new StringBuilder(1000);
            while ((len = reader.read(array, 0, array.length)) > 0) {
                contents.append(array, 0, len);
                Thread.sleep(100);
                if(isInterrupted()) break;
            }

            // Successful download if we get here
            if(!isInterrupted()) {
                long downlaodTime = System.currentTimeMillis() - start;
                String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
                status = time + " " +  downlaodTime + "ms " + contents.length()+ " bytes";
            }else{
                status = "interrupted";
            }
        }
        // Otherwise control jumps to a catch...
        catch (MalformedURLException ignored) {
            status = "err";
        } catch (InterruptedException exception) {
            status = "interrupted";
        } catch (IOException ignored) {
            status = "err";
        }
        // "finally" clause, to close the input stream
        // in any case
        finally {
            try {
                if (input != null) input.close();
            } catch (IOException ignored) {
            }
        }


    }

}







	
