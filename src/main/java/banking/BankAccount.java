
package banking;

public class BankAccount {

    private String accountHolder;
    private long accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder,
                       long accountNumber,
                       double balance) {

        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Display account details
    public void displayDetails() {

        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs. " + balance);
    }

    // Get balance
    public double getBalance() {
        return balance;
    }
}
