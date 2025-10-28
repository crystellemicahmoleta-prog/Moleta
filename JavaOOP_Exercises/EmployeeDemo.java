class Employee {
    private String name;
    private String jobTitle;
    private double salary;

    // Constructor to initialize attributes
    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    // Method to get current salary
    public double getSalary() {
        return salary;
    }

    // Method to update salary by a fixed amount
    public void updateSalary(double amount) {
        this.salary += amount;
    }

    // Method to update salary by a percentage (e.g., 0.1 for 10%)
    public void updateSalaryByPercent(double percent) {
        this.salary += this.salary * percent;
    }

    // Method to display employee details
    public void printEmployee() {
        System.out.println("Name: " + name + ", Job Title: " + jobTitle + ", Salary: " + salary);
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Jane Doe", "Software Engineer", 60000);
        emp.printEmployee();

        // Give a raise of $5,000
        emp.updateSalary(5000);
        emp.printEmployee();

        // Give a 10% raise
        emp.updateSalaryByPercent(0.10);
        emp.printEmployee();
    }
}