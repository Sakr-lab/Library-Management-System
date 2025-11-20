package Employees;
import java.util.ArrayList;
public class Manager extends Employee{

    public Manager(String name,double salary){
        super(name,"Manager",salary);
    }

    public double calculateSalary(){
        return super.getSalary()*1.3;
    }

    // View all librarians
    public void viewLibrarians(ArrayList<Employee> allEmployees) {
        System.out.println("=== List of Librarians ===");
        for(Employee e : allEmployees) {
            if(e.getRole().equalsIgnoreCase("Librarian")) {
                e.displayEmployee();
            }
        }
    }

    // Remove a librarian by ID
    public void removeLibrarian(ArrayList<Employee> allEmployees, int librarianId) {
        allEmployees.removeIf(e -> e.getRole().equalsIgnoreCase("Librarian") && e.getId() == librarianId);
        System.out.println("Librarian with ID " + librarianId + " removed (if existed).");
    }

    // Optional: Add new librarian
    public void addLibrarian(ArrayList<Employee> allEmployees, int id, String name, double salary) {
        allEmployees.add(new Librarian(name, salary));
        System.out.println("Librarian " + name + " added successfully.");
    }


}
