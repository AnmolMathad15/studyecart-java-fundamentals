// ATMAccount class represents a user's bank account
public class ATMAccount {

    // Private variables hide sensitive data
    private double balance;
    private String pin;

    // Constructor initializes account details
    public ATMAccount(double balance, String pin) {
        this.balance = balance;
        this.pin = pin;
    }

    // Getter method to safely access balance
    public double getBalance() {
        return balance;
    }

    // Deposit method with validation
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful.");
        }
        else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    // Withdraw method with validation
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful.");
        }
        else {
            System.out.println("Insufficient Balance or Invalid Amount.");
        }
    }

    // Setter method with PIN validation
    public void setPin(String pin) {

        // PIN must contain exactly 4 digits
        if (pin.length() == 4) {
            this.pin = pin;
            System.out.println("PIN Updated Successfully.");
        }
        else {
            System.out.println("Invalid PIN Length.");
        }
    }
}