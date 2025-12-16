import java.time.LocalDate;

public class Demo {
    public static void main(String[] args) {
        Account account = new Account();
        
        // Simulate the exact scenario from the PDF with dates
        account.setCurrentDate(LocalDate.of(2012, 1, 10));
        account.deposit(1000);
        
        account.setCurrentDate(LocalDate.of(2012, 1, 13));
        account.deposit(2000);
        
        account.setCurrentDate(LocalDate.of(2012, 1, 14));
        account.withdraw(500);
        
        System.out.println("=== Bank Statement ===");
        account.printStatement();
    }
}
