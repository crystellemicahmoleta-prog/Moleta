class BankAccount {
    private String accountNumber;
    private String accountHolder;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount);
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal!");
        }
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Display details
    public void printAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: $" + balance);
    }
}

// SavingsAccount subclass
class SavingsAccount extends BankAccount {
    private double interestRate; // e.g., 0.03 for 3%

    public SavingsAccount(String accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Apply interest to balance
    public void applyInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Applied interest: $" + interest);
    }

    @Override
    public void printAccount() {
        super.printAccount();
        System.out.println("Interest Rate: " + (interestRate * 100) + "%");
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {
        BankAccount ba = new BankAccount("12345", "Alice", 1000.00);
        ba.printAccount();
        ba.deposit(200);
        ba.withdraw(150);
        System.out.println("Current Balance: $" + ba.getBalance());
        System.out.println();

        SavingsAccount sa = new SavingsAccount("54321", "Bob", 2000.00, 0.05);
        sa.printAccount();
        sa.applyInterest();
        System.out.println("Balance after applying interest: $" + sa.getBalance());
    }
}