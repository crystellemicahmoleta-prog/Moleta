import java.util.*;

class MenuItem {
    private String name;
    private double price;
    private List<Integer> ratings;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
        this.ratings = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void addRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            ratings.add(rating);
        } else {
            System.out.println("Rating must be between 1 and 5.");
        }
    }

    public double getAverageRating() {
        if (ratings.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int r : ratings) sum += r;
        return (double) sum / ratings.size();
    }

    public String toString() {
        return name + " ($" + price + "), Avg Rating: " + String.format("%.2f", getAverageRating());
    }
}

class Restaurant {
    private List<MenuItem> menu;

    public Restaurant() {
        menu = new ArrayList<>();
    }

    // Add menu item
    public void addMenuItem(MenuItem item) {
        menu.add(item);
        System.out.println("Added: " + item.getName());
    }

    // Remove menu item by name
    public void removeMenuItem(String name) {
        MenuItem toRemove = null;
        for (MenuItem item : menu) {
            if (item.getName().equalsIgnoreCase(name)) {
                toRemove = item;
                break;
            }
        }
        if (toRemove != null) {
            menu.remove(toRemove);
            System.out.println("Removed: " + toRemove.getName());
        } else {
            System.out.println("Item not found: " + name);
        }
    }

    // Add rating to a menu item
    public void addRatingToItem(String name, int rating) {
        for (MenuItem item : menu) {
            if (item.getName().equalsIgnoreCase(name)) {
                item.addRating(rating);
                System.out.println("Added rating " + rating + " to " + name);
                return;
            }
        }
        System.out.println("Item not found: " + name);
    }

    // Calculate average rating of all menu items
    public double calculateAverageRating() {
        if (menu.isEmpty()) return 0.0;
        double sum = 0;
        int count = 0;
        for (MenuItem item : menu) {
            double avg = item.getAverageRating();
            if (avg > 0.0) {
                sum += avg;
                count++;
            }
        }
        return (count == 0) ? 0.0 : sum / count;
    }

    // Print menu
    public void printMenu() {
        System.out.println("Restaurant Menu:");
        for (MenuItem item : menu) {
            System.out.println(item);
        }
        System.out.println("Average restaurant rating: " + String.format("%.2f", calculateAverageRating()));
    }

    public static void main(String[] args) {
        Restaurant rest = new Restaurant();

        MenuItem pizza = new MenuItem("Pizza", 10.99);
        MenuItem burger = new MenuItem("Burger", 7.99);
        MenuItem pasta = new MenuItem("Pasta", 8.99);

        rest.addMenuItem(pizza);
        rest.addMenuItem(burger);
        rest.addMenuItem(pasta);

        rest.addRatingToItem("Pizza", 5);
        rest.addRatingToItem("Pizza", 4);
        rest.addRatingToItem("Burger", 3);
        rest.addRatingToItem("Burger", 4);
        rest.addRatingToItem("Pasta", 2);

        rest.printMenu();

        rest.removeMenuItem("Burger");
        rest.printMenu();
    }
}