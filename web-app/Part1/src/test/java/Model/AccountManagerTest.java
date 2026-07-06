package Model;

import Model.AccountManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class AccountManagerTest {

    private AccountManager accountManager;

    @BeforeEach
    public void setUp() {
        accountManager = new AccountManager();
    }

    @Test
    public void test1(){
        assertTrue(accountManager.exists("Patrick"));
        assertTrue(accountManager.exists("Molly"));
        assertFalse(accountManager.exists("luka"));
    }

    @Test
    public void test2(){
        assertTrue(accountManager.correctMatch("Patrick", "1234"));
        assertFalse(accountManager.correctMatch("Patrick", "blablu"));
        assertTrue(accountManager.correctMatch("Molly", "FloPup"));
        assertFalse(accountManager.correctMatch("asfafas", "sadgfASF"));

    }

    @Test
    public void test3(){
        accountManager.createAccount("1234", "12345");
        assertTrue(accountManager.exists("1234"));
        assertTrue(accountManager.correctMatch("1234", "12345"));
    }
}
