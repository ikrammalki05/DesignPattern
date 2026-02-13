package taxsystem.visitors;

import taxsystem.employees.SimpleEmployee;
import taxsystem.employees.Manager;
import taxsystem.employees.Freelancer;

public interface Visitor {
    void visit(SimpleEmployee employee);
    void visit(Manager manager);
    void visit(Freelancer freelancer);
}
