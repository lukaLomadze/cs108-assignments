import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class WebWorker extends Thread {
    private String urlS;
    private int rowInd;
    private long startTime;
    private long endTime;
    private WebFrame.Launcher launcher;

    public WebWorker(String url, int rowInd, WebFrame.Launcher launcher) {
        this.urlS = url;
        this.rowInd = rowInd;
        this.launcher = launcher;
    }

    public void run() {
        startTime = System.currentTimeMillis();
        String res = download();
        launcher.update(res, rowInd);
    }


    private String download() {
        InputStream input = null;
        StringBuilder contents = null;
        try {
            URL url = new URL(this.urlS);
            URLConnection connection = url.openConnection();

            // Set connect() to throw an IOException
            // if connection does not succeed in this many msecs.
            if(isInterrupted()) throw new InterruptedException();
            connection.setConnectTimeout(5000);

            connection.connect();
            input = connection.getInputStream();
            if(isInterrupted()) throw new InterruptedException();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));

            char[] array = new char[1000];
            int len;
            contents = new StringBuilder(1000);
            while ((len = reader.read(array, 0, array.length)) > 0) {

                if(isInterrupted()) throw new InterruptedException();
                contents.append(array, 0, len);
                Thread.sleep(100);
            }
            if(isInterrupted()) throw new InterruptedException();
            String date = new SimpleDateFormat("HH:mm:ss").format(new Date());
            endTime = System.currentTimeMillis();
            return date + "  "+ (endTime-startTime)+ " ms  "  + contents.length()+ " bytes";
            // Successful download if we get here

        }
        // Otherwise control jumps to a catch...
        catch (MalformedURLException ignored) {
            System.out.println("MalformedURLException");
            return "err";
        } catch (InterruptedException exception) {
            return "interrupted";
            // YOUR CODE HERE
            // deal with interruption
        } catch (IOException ignored) {
            return "err";
        }
        // "finally" clause, to close the input stream
        // in any case
        finally {
            try {
                if (input != null) input.close();
            } catch (IOException ignored) {
            }
            if(isInterrupted())return "interrupted";
        }


    }

}
