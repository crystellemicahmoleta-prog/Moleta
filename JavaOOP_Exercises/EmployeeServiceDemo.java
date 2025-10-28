import java.time.LocalDate;
import java.time.Period;

class Employee {
    private String name;
    private double salary;
    private LocalDate hireDate;

    // Constructor
    public Employee(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    // Method to calculate years of service
    public int getYearsOfService() {
        LocalDate now = LocalDate.now();
        Period period = Period.between(hireDate, now);
        return period.getYears();
    }

    // Method to print employee details
    public void printEmployee() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + salary);
        System.out.println("Hire Date: " + hireDate);
        System.out.println("Years of Service: " + getYearsOfService());
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Alice Johnson", 75000, LocalDate.of(2016, 5, 15));
        emp.printEmployee();
    }
}