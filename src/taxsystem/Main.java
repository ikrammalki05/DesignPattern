package taxsystem;

import taxsystem.employees.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();

        employees.add(new SimpleEmployee(5000));
        employees.add(new Manager(8000, 2000));
        employees.add(new Freelancer(100, 40));

        System.out.println("======= TAX SYSTEM (BEFORE VISITOR) =======\n");

        for (Employee e : employees) {
            e.generateReport();
            System.out.println("----------------------------------");
        }
    }
}
