package taxsystem.employees;

import taxsystem.visitors.Visitor;

public class Manager implements Employee {

    private double salary;
    private double bonus;

    public Manager(double salary, double bonus) {
        this.salary = salary;
        this.bonus = bonus;
    }

    public double getSalary() {
        return salary;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
