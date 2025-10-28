class Pet {
    protected String name;
    protected String species;
    protected int age; // in pet years

    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    // Display pet details
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " (pet years)");
    }

    // Calculate age in human years (default: 1 pet year = 7 human years)
    public int ageInHumanYears() {
        return age * 7;
    }
}

// Dog subclass
class Dog extends Pet {
    private String favoriteToy;

    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Favorite Toy: " + favoriteToy);
        System.out.println("Age in Human Years: " + ageInHumanYears());
    }

    // Optionally, override age conversion for dogs (1st year = 15, 2nd = 9, rest = 5 each)
    @Override
    public int ageInHumanYears() {
        if (age == 1) return 15;
        if (age == 2) return 15 + 9;
        if (age > 2) return 15 + 9 + (age - 2) * 5;
        return 0;
    }
}

// Bird subclass
class Bird extends Pet {
    private double wingspan; // in centimeters

    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Wingspan: " + wingspan + " cm");
        System.out.println("Age in Human Years: " + ageInHumanYears());
    }

    // Optionally, override age conversion for birds (1 pet year = 4 human years)
    @Override
    public int ageInHumanYears() {
        return age * 4;
    }
}

// Demo class
public class PetDemo {
    public static void main(String[] args) {
        Dog dog = new Dog("Buddy", 5, "Rubber Ball");
        Bird bird = new Bird("Tweety", 3, 25.5);

        System.out.println("Dog Details:");
        dog.displayDetails();
        System.out.println();

        System.out.println("Bird Details:");
        bird.displayDetails();
    }
}