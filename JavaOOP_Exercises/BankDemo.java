import java.util.ArrayList;

class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount + " to account " + accountNumber);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from account " + accountNumber);
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal!");
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public String toString() {
        return "Account Number: " + accountNumber +
               ", Holder: " + accountHolder +
               ", Balance: $" + balance;
    }
}

class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    // Add account
    public void addAccount(Account acc) {
        accounts.add(acc);
        System.out.println("Account added: " + acc.getAccountNumber());
    }

    // Remove account by account number
    public void removeAccount(String accountNumber) {
        Account toRemove = null;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                toRemove = acc;
                break;
            }
        }
        if (toRemove != null) {
            accounts.remove(toRemove);
            System.out.println("Account removed: " + accountNumber);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Deposit money to an account
    public void deposit(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Withdraw money from an account
    public void withdraw(String accountNumber, double amount) {
        Account acc = findAccount(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
        } else {
            System.out.println("Account not found: " + accountNumber);
        }
    }

    // Helper method to find account by account number
    private Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    // Print all accounts
    public void printAccounts() {
        System.out.println("Bank Accounts:");
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }

    public static void main(String[] args) {
        Bank bank = new Bank();

        Account acc1 = new Account("123", "Alice", 1000);
        Account acc2 = new Account("456", "Bob", 500);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        bank.deposit("123", 200);
        bank.withdraw("456", 100);

        bank.printAccounts();

        bank.removeAccount("123");
        bank.printAccounts();
    }
}