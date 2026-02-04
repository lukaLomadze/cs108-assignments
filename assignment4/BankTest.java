
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.StreamTokenizer;
import java.util.StringTokenizer;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {
    private Bank bank= new Bank();
    @Test
    public void testEmpty() {
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);
        try {
             Bank.main(new String[]{});
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        assertEquals("Args: transaction-file [num-workers [limit]]", output.toString());

    }
    @Test
    public void test5k() {
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);

        try {
            Bank.main(new String[]{"5k.txt", "8"});
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

       String res = output.toString().replaceAll("1000", "*");
       int count=0;
        for(int i=0;i<res.length();i++) {
            if(res.charAt(i)=='*') {
                count++;
            }
        }
        assertEquals(20, count);

    }
@Test
    public void testProcess() throws InterruptedException {
        bank.processFile("100k.txt",20);
        String res = bank.getResponse();
        StringTokenizer stok = new StringTokenizer(res);
        int count=0;
        while(stok.hasMoreTokens()) {
            if(stok.nextToken().equals("Transactions:")) {
                count+=Integer.parseInt(stok.nextToken());
            }
        }
        assertEquals(200000, count); // one transaction is included in 2 accounts.

        //now with single thread
        bank.processFile("100k.txt",1);
        res = bank.getResponse();
        stok = new StringTokenizer(res);
        count=0;
        while(stok.hasMoreTokens()) {
            if(stok.nextToken().equals("Transactions:")) {
                count+=Integer.parseInt(stok.nextToken());
            }
        }
        assertEquals(200000, count);




    }


    @Test
    public void testNoTransactions() {
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);

        try {
            Bank.main(new String[]{"empty.txt", "8"});
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        String res = output.toString().replaceAll("1000", "*");
        int count=0;
        for(int i=0;i<res.length();i++) {
            if(res.charAt(i)=='*') {
                count++;
            }
        }
        assertEquals(20, count);

    }


}
