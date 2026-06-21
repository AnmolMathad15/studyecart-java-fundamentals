// Main class contains the main() method
// Program execution starts from here
public class Main {

    public static void main(String[] args) {

        // Creating ATM account object with initial balance and PIN
        ATMAccount user1 = new ATMAccount(10000.0, "1234");

        // Displaying initial account balance
        System.out.println("===== Initial Account Details =====");
        System.out.println("Current Balance : Rs." + user1.getBalance());

        System.out.println();

        // Depositing a valid amount
        System.out.println("Depositing Rs.2000...");
        user1.deposit(2000);

        // Attempting an invalid deposit
        System.out.println("Depositing Rs.-500...");
        user1.deposit(-500);

        System.out.println();

        // Withdrawing a valid amount
        System.out.println("Withdrawing Rs.3000...");
        user1.withdraw(3000);

        // Attempting withdrawal beyond available balance
        System.out.println("Withdrawing Rs.15000...");
        user1.withdraw(15000);

        System.out.println();

        // Updating PIN with valid input
        System.out.println("Updating PIN to 5678...");
        user1.setPin("5678");

        // Attempting invalid PIN update
        System.out.println("Updating PIN to 12...");
        user1.setPin("12");

        System.out.println();

        // Displaying final balance
        System.out.println("===== Final Account Details =====");
        System.out.println("Updated Balance : Rs." + user1.getBalance());
    }
}