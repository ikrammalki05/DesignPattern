package taxsystem;

import taxsystem.employees.*;
import taxsystem.visitors.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new SimpleEmployee(5000));
        employees.add(new Manager(8000, 2000));
        employees.add(new Freelancer(100, 40));

        Visitor taxVisitor = new TaxVisitor();
        Visitor salaryVisitor = new SalaryVisitor();
        Visitor reportVisitor = new ReportVisitor();

        System.out.println("===== TAX CALCULATION =====");
        for (Employee e : employees) {
            e.accept(taxVisitor);
        }

        System.out.println("\n===== NET SALARY CALCULATION =====");
        for (Employee e : employees) {
            e.accept(salaryVisitor);
        }

        System.out.println("\n===== REPORT GENERATION =====");
        for (Employee e : employees) {
            e.accept(reportVisitor);
        }
    }
}
