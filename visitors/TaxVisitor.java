package taxsystem.visitors;

import taxsystem.employees.SimpleEmployee;
import taxsystem.employees.Manager;
import taxsystem.employees.Freelancer;

public class TaxVisitor implements Visitor {

    @Override
    public void visit(SimpleEmployee employee) {
        double tax = employee.getSalary() * 0.15;
        System.out.println("Tax for Simple Employee: " + tax);
    }

    @Override
    public void visit(Manager manager) {
        double total = manager.getSalary() + manager.getBonus();
        double tax = total * 0.25;
        System.out.println("Tax for Manager: " + tax);
    }

    @Override
    public void visit(Freelancer freelancer) {
        double total = freelancer.getHourlyRate() * freelancer.getHoursWorked();
        double tax = total * 0.10;
        System.out.println("Tax for Freelancer: " + tax);
    }
}
