package taxsystem.employees;

public class Manager implements Employee {

    private double salary;
    private double bonus;

    public Manager(double salary, double bonus) {
        this.salary = salary;
        this.bonus = bonus;
    }

    @Override
    public double calculateTax() {
        double total = salary + bonus;
        return total * 0.25;
    }

    @Override
    public double calculateNetSalary() {
        double total = salary + bonus;
        return total - calculateTax();
    }

    @Override
    public void generateReport() {
        System.out.println("===== REPORT MANAGER =====");
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total: " + (salary + bonus));
        System.out.println("Tax: " + calculateTax());
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}
