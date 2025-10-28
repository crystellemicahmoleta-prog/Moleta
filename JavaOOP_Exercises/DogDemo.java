class Dog {
    private String name;
    private String breed;

    // Constructor to initialize name and breed
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Setter for breed
    public void setBreed(String breed) {
        this.breed = breed;
    }

    // Method to print dog's details
    public void printDog() {
        System.out.println("Name: " + name + ", Breed: " + breed);
    }

    public static void main(String[] args) {
        Dog d1 = new Dog("Max", "Beagle");
        Dog d2 = new Dog("Bella", "Labrador");

        // Modify attributes using setters
        d1.setName("Charlie");
        d1.setBreed("Poodle");

        d2.setName("Lucy");
        d2.setBreed("German Shepherd");

        // Print updated values
        d1.printDog();
        d2.printDog();
    }
}