package taxsystem.employees;

public class SimpleEmployee implements Employee {

    private double salary;

    public SimpleEmployee(double salary) {
        this.salary = salary;
    }

    @Override
    public double calculateTax() {
        return salary * 0.15;
    }

    @Override
    public double calculateNetSalary() {
        return salary - calculateTax();
    }

    @Override
    public void generateReport() {
        System.out.println("===== REPORT SIMPLE EMPLOYEE =====");
        System.out.println("Salary: " + salary);
        System.out.println("Tax: " + calculateTax());
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}
