package ro.uvt.fi.dp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankPatternTest {

    @Test
    public void testSingleton() {
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();
        assertSame(l1, l2, "singleton not working, more than one instance rip!");
    }

    @Test
    public void testbuilderandfactory() {
        Client client = new Client.Builder()
                .setName("Test User")
                .setAddress("Timisoara")
                .addAccount(Account.TYPE.RON, "RON123", 1000.0)
                .build();

        assertEquals("Test User", client.getName());
        assertNotNull(client.getAccount("RON123"), "The ccount wasn't created.");
    }

    @Test
    public void testinterest() {
        Account ronLow = factoryaccounts.createAccount(Account.TYPE.RON, "R1", 100.0);
        assertEquals(0.03, ronLow.getInterest(), "for less that 500 interest is 3%");

        Account ronHigh = factoryaccounts.createAccount(Account.TYPE.RON, "R2", 1000.0);
        assertEquals(0.08, ronHigh.getInterest(), "for more than 500 interest is 8%");
    }

    @Test
    public void testtransfer() {
        Account acc1 = factoryaccounts.createAccount(Account.TYPE.RON, "ACC1", 100.0);
        Account acc2 = factoryaccounts.createAccount(Account.TYPE.RON, "ACC2", 100.0);
        acc1.transfer(acc2, 50.0);
        assertEquals(150.0, acc1.getTotalAmount() / 1.03, 0.1);
        assertEquals(50.0, acc2.getTotalAmount() / 1.03, 0.1);
    }
}