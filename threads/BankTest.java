import org.junit.Test;

import java.io.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class BankTest {
    private String file1 = "5k.txt";
    private String file2 = "100k.txt";
    private static int[] trans5k = {
            494, 432, 506, 472, 486, 490, 446, 452, 420, 442,
            466, 478, 480, 446, 484, 476, 508, 500, 566, 488
    };
    private static int[] trans100k = {
            9880, 8640, 10120, 9440, 9720, 9800, 8920, 9040, 8400, 8840,
            9320, 9560, 9600, 8920, 9680, 9520, 10160, 10000, 11320, 9760
    };


    @Test
    public void test1(){
        Bank b = new Bank();
        b.processFile(file1, 1);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans5k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test2(){
        Bank b = new Bank();
        b.processFile(file1, 5);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans5k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test3(){
        Bank b = new Bank();
        b.processFile(file1, 15);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans5k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test4(){
        Bank b = new Bank();
        b.processFile(file1, 50);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans5k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test5(){
        Bank b = new Bank();
        b.processFile(file2, 1);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans100k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test6(){
        Bank b = new Bank();
        b.processFile(file2, 5);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans100k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test7(){
        Bank b = new Bank();
        b.processFile(file2, 15);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans100k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test8(){
        Bank b = new Bank();
        b.processFile(file2, 50);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans100k[i], b.getAccount(i).getTransactions());
        }
    }

    @Test
    public void test9(){
        Bank b = new Bank();
        b.processFile(file2, 500);
        for (int i = 0; i < b.ACCOUNTS; i++) {
            assertEquals(1000, b.getAccount(i).getBalance());
            assertEquals(trans100k[i], b.getAccount(i).getTransactions());
        }
    }




    @Test
    public void test10() {
        Account a = new Account(null, 2341, 42562435);
        assertEquals("acct:2341 bal:42562435 trans:0", a.toString());
    }

    @Test
    public void test11() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Bank.main(new String[]{file1});
        assertTrue(out.toString().contains("acct:0 bal:1000 trans:494"));
    }


    @Test
    public void test12() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        Bank.main(new String[]{});
        assertEquals("Args: transaction-file [num-workers [limit]]", out.toString().trim());
    }
}
