package taxsystem.employees;

import taxsystem.visitors.Visitor;

public class SimpleEmployee implements Employee {

    private double salary;

    public SimpleEmployee(double salary) {
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
