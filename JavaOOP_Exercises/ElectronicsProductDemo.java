class ElectronicsProduct {
    private String productId;
    private String name;
    private double price;
    private double discount; // Discount as a percentage (e.g., 0.10 for 10%)

    // Constructor
    public ElectronicsProduct(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.discount = 0.0;
    }

    // Apply discount (e.g., 0.15 for 15%)
    public void applyDiscount(double discount) {
        if (discount >= 0 && discount <= 1) {
            this.discount = discount;
            System.out.println("Applied discount of " + (discount * 100) + "% to " + name);
        } else {
            System.out.println("Invalid discount value.");
        }
    }

    // Calculate final price after discount
    public double getFinalPrice() {
        return price * (1 - discount);
    }

    public void printProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Original Price: $" + price);
        System.out.println("Discount: " + (discount * 100) + "%");
        System.out.println("Final Price: $" + String.format("%.2f", getFinalPrice()));
    }
}

// Subclass WashingMachine
class WashingMachine extends ElectronicsProduct {
    private int warrantyPeriod; // in months

    public WashingMachine(String productId, String name, double price, int warrantyPeriod) {
        super(productId, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    // Extend warranty by additional months
    public void extendWarranty(int months) {
        if (months > 0) {
            warrantyPeriod += months;
            System.out.println("Warranty extended by " + months + " months. Total warranty: " + warrantyPeriod + " months.");
        } else {
            System.out.println("Invalid number of months to extend warranty.");
        }
    }

    @Override
    public void printProduct() {
        super.printProduct();
        System.out.println("Warranty Period: " + warrantyPeriod + " months");
    }
}

// Demo class
public class ElectronicsProductDemo {
    public static void main(String[] args) {
        ElectronicsProduct ep = new ElectronicsProduct("EP1001", "Smartphone", 800.00);
        ep.applyDiscount(0.1); // 10% discount
        ep.printProduct();

        System.out.println();

        WashingMachine wm = new WashingMachine("WM2002", "SuperWash 3000", 1200.00, 24);
        wm.applyDiscount(0.15); // 15% discount
        wm.extendWarranty(12); // extend by 12 months
        wm.printProduct();
    }
}