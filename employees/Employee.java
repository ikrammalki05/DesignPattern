package taxsystem.employees;

import taxsystem.visitors.Visitor;

public interface Employee {
    void accept(Visitor visitor);
}
