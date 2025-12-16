import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    
    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account();
    }

    @Test
    void shouldDepositMoney() {
        account.deposit(1000);
        assertEquals(1000, account.getBalance());
    }

    @Test
    void shouldWithdrawMoney() {
        account.deposit(1000);
        account.withdraw(500);
        assertEquals(500, account.getBalance());
    }

    @Test
    void shouldHandleMultipleTransactions() {
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        assertEquals(2500, account.getBalance());
    }

    @Test
    void shouldThrowExceptionForNegativeDeposit() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-100);
        });
        assertEquals("Deposit amount must be positive", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNegativeWithdrawal() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(-100);
        });
        assertEquals("Withdrawal amount must be positive", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForInsufficientBalance() {
        account.deposit(500);
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            account.withdraw(1000);
        });
        assertEquals("Insufficient balance", exception.getMessage());
    }

    @Test
    void shouldPrintStatement() {
        // This test just verifies printStatement doesn't throw exceptions
        account.deposit(1000);
        account.deposit(2000);
        account.withdraw(500);
        
        assertDoesNotThrow(() -> account.printStatement());
    }
}
