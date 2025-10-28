class Building {
    protected String address;
    protected int numberOfFloors;
    protected double totalArea; // in square meters

    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.totalArea = totalArea;
    }

    public void displayInfo() {
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sq.m");
    }
}

class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double rentPerApartment; // rent for each apartment

    public ResidentialBuilding(String address, int numberOfFloors, double totalArea, int numberOfApartments, double rentPerApartment) {
        super(address, numberOfFloors, totalArea);
        this.numberOfApartments = numberOfApartments;
        this.rentPerApartment = rentPerApartment;
    }

    // Calculate total rent for all apartments
    public double calculateTotalRent() {
        return numberOfApartments * rentPerApartment;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Apartments: " + numberOfApartments);
        System.out.println("Rent per Apartment: $" + rentPerApartment);
        System.out.println("Total Rent: $" + calculateTotalRent());
    }
}

class CommercialBuilding extends Building {
    private double officeSpace; // in square meters
    private double rentPerSqm; // rent per square meter

    public CommercialBuilding(String address, int numberOfFloors, double totalArea, double officeSpace, double rentPerSqm) {
        super(address, numberOfFloors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqm = rentPerSqm;
    }

    // Calculate total rent for office space
    public double calculateTotalRent() {
        return officeSpace * rentPerSqm;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Office Space: " + officeSpace + " sq.m");
        System.out.println("Rent per sq.m: $" + rentPerSqm);
        System.out.println("Total Rent: $" + calculateTotalRent());
    }
}

// Demo class
public class BuildingDemo {
    public static void main(String[] args) {
        ResidentialBuilding rb = new ResidentialBuilding(
                "123 Main St", 5, 2000.0, 20, 800.0);
        CommercialBuilding cb = new CommercialBuilding(
                "456 Commerce Ave", 10, 5000.0, 3500.0, 35.0);

        System.out.println("Residential Building:");
        rb.displayInfo();
        System.out.println();

        System.out.println("Commercial Building:");
        cb.displayInfo();
    }
}