import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Account implements AccountService {
    
    private final List<Transaction> transactions;
    private int balance;
    private LocalDate currentDate; // For testing with specific dates

    public Account() {
        this.transactions = new ArrayList<>();
        this.balance = 0;
        this.currentDate = null; // null means use LocalDate.now()
    }

    @Override
    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        balance += amount;
        LocalDate date = (currentDate != null) ? currentDate : LocalDate.now();
        transactions.add(new Transaction(date, amount, balance));
    }

    @Override
    public void withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        
        balance -= amount;
        LocalDate date = (currentDate != null) ? currentDate : LocalDate.now();
        transactions.add(new Transaction(date, -amount, balance));
    }

    @Override
    public void printStatement() {
        System.out.println("Date || Amount || Balance");
        
        // Print transactions in reverse order (most recent first)
        // Using ArrayList.get(i) for O(1) access time
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);
            System.out.println(t.getFormattedDate() + " || " + t.getAmount() + " || " + t.getBalance());
        }
    }
    
    // Helper method for testing - not part of the interface
    int getBalance() {
        return balance;
    }
    
    // Package-private method to set date for testing purposes
    void setCurrentDate(LocalDate date) {
        this.currentDate = date;
    }
}
