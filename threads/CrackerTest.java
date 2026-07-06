import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.security.NoSuchAlgorithmException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CrackerTest {




    @Test
    public void test1() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{});
        assertEquals("Args: target length [workers]", out.toString().trim());
    }

    @Test
    public void test2() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"a"});
        assertEquals("86f7e437faa5a7fce15d1ddcb9eaeaea377667b8", out.toString().trim());
    }

    @Test
    public void test3() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"fm"});
        assertEquals("adeb6f2a18fe33af368d91b09587b68e3abcb9a7", out.toString().trim());
    }

    @Test
    public void test4() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"86f7e437faa5a7fce15d1ddcb9eaeaea377667b8", "1", "1"});
        assertTrue(out.toString().contains("a"));
        assertTrue(out.toString().contains("all done"));
    }

    @Test
    public void test5() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"adeb6f2a18fe33af368d91b09587b68e3abcb9a7", "2", "1"});
        assertTrue(out.toString().contains("fm"));
    }

    @Test
    public void test6() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"86f7e437faa5a7fce15d1ddcb9eaeaea377667b8", "1", "5"});
        assertTrue(out.toString().contains("a"));
    }

    @Test
    public void test7() throws InterruptedException, NoSuchAlgorithmException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Cracker.main(new String[]{"adeb6f2a18fe33af368d91b09587b68e3abcb9a7", "2", "40"});
        assertTrue(out.toString().contains("fm"));
    }
}
