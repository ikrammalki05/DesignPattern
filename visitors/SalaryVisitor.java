package taxsystem.visitors;

import taxsystem.employees.SimpleEmployee;
import taxsystem.employees.Manager;
import taxsystem.employees.Freelancer;

public class SalaryVisitor implements Visitor {

    @Override
    public void visit(SimpleEmployee employee) {
        double tax = employee.getSalary() * 0.15;
        double net = employee.getSalary() - tax;
        System.out.println("Net Salary for Simple Employee: " + net);
    }

    @Override
    public void visit(Manager manager) {
        double total = manager.getSalary() + manager.getBonus();
        double tax = total * 0.25;
        double net = total - tax;
        System.out.println("Net Salary for Manager: " + net);
    }

    @Override
    public void visit(Freelancer freelancer) {
        double total = freelancer.getHourlyRate() * freelancer.getHoursWorked();
        double tax = total * 0.10;
        double net = total - tax;
        System.out.println("Net Salary for Freelancer: " + net);
    }
}
