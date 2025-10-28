class Person {
    private String name;
    private int age;

    // Constructor to set name and age
    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    // Method to print person details
    public void printPerson(){
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Main method to test the class
    public static void main(String[] args){
        Person p1 = new Person("Alice", 22);
        Person p2 = new Person("Bob", 30);

        p1.printPerson();
        p2.printPerson();
    }
}