import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
public class CrackerTest {
    @Test
    public void testGeneration() throws NoSuchAlgorithmException {
        Cracker c = new Cracker();

        String res = c.generate("molly");
        assertEquals("4181eecbd7a755d19fdf73887c54837cbecf63fd", res);

        res = c.generate("luka");
        assertEquals("e69a756ac71279bfe707cf457c3331b5a413c5a7",res);

        res = c.generate("a!");
        assertEquals("34800e15707fae815d7c90d49de44aca97e2d759" ,res);

        res = c.generate("xyz");
        assertEquals("66b27417d37e024c46526c2f6d358a754fc552f3" ,res);

    }
    @Test
    public void testCracker() throws  InterruptedException {
        Cracker c = new Cracker();
        c.cracke("66b27417d37e024c46526c2f6d358a754fc552f3",3,1);
        ArrayList<String> res = c.getResults();
        assertEquals(1,res.size());
        assertEquals("xyz",res.get(0));


        c.cracke("adeb6f2a18fe33af368d91b09587b68e3abcb9a7",2,8);
        res = c.getResults();
        assertEquals(1,res.size());
        assertEquals("fm",res.get(0));

        ArrayList<Integer> diapazons = c.getDiapazons();
        assertTrue(diapazons.size()%2 == 0);
        assertTrue(diapazons.size()==16); // tests if all the threads have started
        for(int i =1;i<diapazons.size()-2;i+=2) {
            // this checks ranges
            assertTrue(diapazons.get(i) +1 == diapazons.get(i+1));

        }


    }
    @Test
    public void testMainGeneration() throws NoSuchAlgorithmException, InterruptedException {
        Cracker c = new Cracker();
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);
        c.main(new String[]{"a"});
        assertTrue(output.toString().contains("86f7e437faa5a7fce15d1ddcb9eaeaea377667b8"));
    }

    @Test
    public void testMainCracking() throws NoSuchAlgorithmException, InterruptedException {
        Cracker c = new Cracker();
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);
        c.main(new String[]{"34800e15707fae815d7c90d49de44aca97e2d759", "2", "5"});

        assertTrue(output.toString().contains("all done"));
        assertTrue(output.toString().contains("a!"));


    }

    @Test
    public void testMainWithoutArguments() throws NoSuchAlgorithmException, InterruptedException {
        Cracker c = new Cracker();
        OutputStream output = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(output);
        System.setOut(printStream);
        c.main(new String[]{});
        assertTrue(output.toString().contains("Args: target length [workers]"));


    }





}
