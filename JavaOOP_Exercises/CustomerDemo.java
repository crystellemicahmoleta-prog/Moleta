import java.util.ArrayList;
import java.util.List;

// Customer class
class Customer {
    private String name;
    private String email;
    private List<Double> purchaseHistory;

    // Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    // Add a purchase
    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.println("Added purchase: $" + amount);
        } else {
            System.out.println("Invalid purchase amount.");
        }
    }

    // Calculate total expenditure
    public double getTotalExpenditure() {
        double total = 0.0;
        for (double purchase : purchaseHistory) {
            total += purchase;
        }
        return total;
    }

    // Print customer details
    public void printCustomer() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Purchase history: " + purchaseHistory);
        System.out.println("Total expenditure: $" + String.format("%.2f", getTotalExpenditure()));
    }
}

// LoyalCustomer subclass
class LoyalCustomer extends Customer {
    private double discountRate; // e.g., 0.10 for 10%

    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

    // Apply discount to a purchase
    public double applyDiscount(double amount) {
        if (amount > 0) {
            double discountedAmount = amount * (1 - discountRate);
            System.out.println("Original amount: $" + amount + ", Discounted amount: $" + String.format("%.2f", discountedAmount));
            return discountedAmount;
        } else {
            System.out.println("Invalid amount for discount.");
            return 0.0;
        }
    }

    // Print customer details with discount
    @Override
    public void printCustomer() {
        super.printCustomer();
        System.out.println("Discount rate: " + (discountRate * 100) + "%");
    }
}

// Demo
public class CustomerDemo {
    public static void main(String[] args) {
        Customer customer = new Customer("Alice Smith", "alice@example.com");
        customer.addPurchase(50.0);
        customer.addPurchase(120.5);
        customer.printCustomer();

        System.out.println();

        LoyalCustomer loyalCustomer = new LoyalCustomer("Bob Jones", "bob@example.com", 0.15);
        loyalCustomer.addPurchase(loyalCustomer.applyDiscount(200.0));
        loyalCustomer.addPurchase(loyalCustomer.applyDiscount(80.0));
        loyalCustomer.printCustomer();
    }
}