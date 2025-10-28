import java.util.ArrayList;

// Product class to store product details
class Product {
    private String name;
    private int quantity;

    // Constructor
    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    // Getters
    public String getName() {
        return name;
    }
    public int getQuantity() {
        return quantity;
    }

    // Set quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // toString for display
    public String toString() {
        return name + " (Quantity: " + quantity + ")";
    }
}

// Inventory class to manage products
class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    // Add a product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Added: " + product);
    }

    // Remove a product
    public void removeProduct(String productName) {
        Product toRemove = null;
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(productName)) {
                toRemove = p;
                break;
            }
        }
        if (toRemove != null) {
            products.remove(toRemove);
            System.out.println("Removed: " + toRemove);
        } else {
            System.out.println("Product not found: " + productName);
        }
    }

    // Check and print low inventory products (quantity <= threshold)
    public void checkLowInventory(int threshold) {
        System.out.println("Low Inventory Products (threshold: " + threshold + "):");
        boolean found = false;
        for (Product p : products) {
            if (p.getQuantity() <= threshold) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products below threshold.");
        }
    }

    // Print all products
    public void printInventory() {
        System.out.println("Current Inventory:");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.addProduct(new Product("Apples", 10));
        inv.addProduct(new Product("Bananas", 3));
        inv.addProduct(new Product("Oranges", 1));

        inv.printInventory();
        inv.checkLowInventory(4);

        inv.removeProduct("Bananas");
        inv.printInventory();
    }
}