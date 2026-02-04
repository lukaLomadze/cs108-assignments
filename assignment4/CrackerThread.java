import java.lang.reflect.Array;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;

public class CrackerThread extends Thread {
    private int start;
    private int end;
    private int len;
    private byte[] targ;
    private CountDownLatch latch;
    private ArrayList<String> results;


    public CrackerThread(int start, int end, int len, String targ, CountDownLatch latch, ArrayList<String> results) {
        this.start = start;
        this.end = end;
        this.len = len;
        this.targ = Cracker.hexToArray(targ);
        this.latch = latch;
        this.results = results;

    }
    public void run() {
        for(int i = start; i <= end; i++) {
            rec(""+ Cracker.CHARS[i]);
        }
        latch.countDown();
    }

    private void rec( String curr){
        if(curr.length() > len )return;
        if(cmp(curr)){
            synchronized(results){
                results.add(curr);
            }
           // System.out.println(curr);
        }
        for(char c : Cracker.CHARS){
            rec( curr+c);
        }
    }

    private boolean cmp(String curr)  {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA");
            return Arrays.equals(md.digest(curr.getBytes()), targ);
        }catch(NoSuchAlgorithmException e) {
            e.printStackTrace(); return false;
        }

    }

}
