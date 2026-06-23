package essos.freecities.braavos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestIronBank {

    private IronBank bank;
    private Account account;

    @BeforeEach
    void setUp() {
        bank = new IronBank();
        account = new Account("Tywin Lannister");
    }

    @AfterEach
    public void tearDown() {
        this.bank = null;
        this.account = null;
    }

    @Test
    void testBankEmpty() {
        // Dummy test - Not graded - Shown for completeness of the test coverage
        assertTrue(true);
    }

    /* Chapter 1 */
    // TODO: Question 2
    //   - Implement the following test methods:
    @Test
    void testAddAbsent() throws Exception {
        bank.add(account);
        assertTrue(bank.contains(account.getName()));
    }

    @Test
    void testAddPresent() throws Exception {
        bank.add(account);
        assertThrows(Exception.class,()-> bank.add(account));
    }

    /* Chapter 2 */
    // TODO: Question 4
    //   - Change the setup() method to initialize the test account with a non-zero loanAllowance value
    //   - Implement the following test methods:
    @Test
    void testIsLoanEligible() {
        account.setBalance(1L);
        account.setLoanAllowance(1L);
        assertTrue(bank.isLoanEligible(account));

    }

    @Test
    void testIsNotLoanEligible() {
        account.setBalance(-1L);
        account.setLoanAllowance(-1L);
        assertFalse(bank.isLoanEligible(account));

    }

    // TODO: Question 5
    //   - Implement the following test methods:
    @Test
    public void testBorrowNotInIronBank() {
        Account account=new Account("1");
        assertThrows(Exception.class,()->bank.borrow(account.getName(),1));
    }

    @Test
    public void testBorrowNotLoanEligible() {

    }

    @Test
    public void testBorrowProperAmount() {
        throw new UnsupportedOperationException("This test is not implemented.");
    }

    @Test
    public void testBorrowProperAmountLessThanAmount() {
        throw new UnsupportedOperationException("This test is not implemented.");
    }
}
