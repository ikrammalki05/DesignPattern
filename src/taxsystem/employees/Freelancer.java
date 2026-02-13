package taxsystem.employees;

public class Freelancer implements Employee {

    private double hourlyRate;
    private int hoursWorked;

    public Freelancer(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateTax() {
        double total = hourlyRate * hoursWorked;
        return total * 0.10;
    }

    @Override
    public double calculateNetSalary() {
        double total = hourlyRate * hoursWorked;
        return total - calculateTax();
    }

    @Override
    public void generateReport() {
        System.out.println("===== REPORT FREELANCER =====");
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Total: " + (hourlyRate * hoursWorked));
        System.out.println("Tax: " + calculateTax());
        System.out.println("Net Salary: " + calculateNetSalary());
    }
}
