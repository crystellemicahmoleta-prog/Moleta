import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Customer class for demonstration
class Customer {
    private String name;
    private String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return name + " (" + email + ")";
    }
}

// Base class
class CustomerOrder {
    protected String orderId;
    protected Customer customer;
    protected LocalDate orderDate;

    public CustomerOrder(String orderId, Customer customer, LocalDate orderDate) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
    }

    public void printOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer);
        System.out.println("Order Date: " + orderDate);
    }
}

// Subclass for online orders
class OnlineOrder extends CustomerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    public OnlineOrder(String orderId, Customer customer, LocalDate orderDate,
                       String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Order placed";
    }

    // Simple method to calculate delivery time based on address
    // (for demo purposes, just returns days based on location string)
    public int calculateDeliveryTime() {
        if (deliveryAddress.toLowerCase().contains("city")) {
            return 2; // 2 days for city deliveries
        } else if (deliveryAddress.toLowerCase().contains("suburb")) {
            return 4; // 4 days for suburbs
        } else {
            return 7; // 7 days for rural/other
        }
    }

    // Update tracking status
    public void updateTrackingStatus(String newStatus) {
        trackingStatus = newStatus;
        System.out.println("Tracking status updated to: " + trackingStatus);
    }

    // Override to print extra details
    @Override
    public void printOrderDetails() {
        super.printOrderDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
        System.out.println("Estimated Delivery Time: " + calculateDeliveryTime() + " days");
        LocalDate deliveryDate = orderDate.plusDays(calculateDeliveryTime());
        System.out.println("Estimated Delivery Date: " + deliveryDate);
    }
}

// Demo
public class CustomerOrderDemo {
    public static void main(String[] args) {
        Customer customer = new Customer("Jane Doe", "jane@example.com");
        CustomerOrder order = new CustomerOrder("ORD123", customer, LocalDate.of(2025, 10, 25));
        System.out.println("In-store Order Details:");
        order.printOrderDetails();

        System.out.println("\nOnline Order Details:");
        OnlineOrder onlineOrder = new OnlineOrder(
            "ORD456", customer, LocalDate.of(2025, 10, 26), "123 Main City Blvd", "TRACK98765"
        );
        onlineOrder.printOrderDetails();
        onlineOrder.updateTrackingStatus("Shipped");
        onlineOrder.updateTrackingStatus("Out for delivery");
        onlineOrder.updateTrackingStatus("Delivered");
    }
}