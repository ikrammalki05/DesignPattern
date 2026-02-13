package taxsystem.visitors;

import taxsystem.employees.SimpleEmployee;
import taxsystem.employees.Manager;
import taxsystem.employees.Freelancer;

public class ReportVisitor implements Visitor {

    @Override
    public void visit(SimpleEmployee employee) {
        System.out.println("Report -> Simple Employee | Salary: " + employee.getSalary());
    }

    @Override
    public void visit(Manager manager) {
        System.out.println("Report -> Manager | Salary: " + manager.getSalary() + " | Bonus: " + manager.getBonus());
    }

    @Override
    public void visit(Freelancer freelancer) {
        System.out.println("Report -> Freelancer | Rate: " + freelancer.getHourlyRate() +
                " | Hours: " + freelancer.getHoursWorked());
    }
}
