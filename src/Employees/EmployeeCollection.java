package Employees;
import java.util.ArrayList;

public class EmployeeCollection {
    private ArrayList<Employee> employees;

    public EmployeeCollection() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) { employees.add(e); }

    public void removeEmployee(int id) { employees.removeIf(emp -> emp.getId() == id); }

    public void displayAllEmployees() {
        for(Employee e : employees) e.displayEmployee();
    }
}

