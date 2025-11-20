package Library;

import Employees.*;
import Store.*;

import java.util.Scanner;

import java.util.ArrayList;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ====== Employee Collection ======
        ArrayList<Employee> allEmployees = new ArrayList<>();
        Manager manager = new Manager( "Alice", 5000);
        Librarian librarian1 = new Librarian( "Bob", 3000);
        Librarian librarian2 = new Librarian("Clara", 3200);

        allEmployees.add(manager);
        allEmployees.add(librarian1);
        allEmployees.add(librarian2);

        // ====== Book Collection ======
        BookCollection books = new BookCollection();
        books.addBook(new Book(1, "Java 101", "Author A", "Programming", 2023, 5));
        books.addBook(new Book(2, "Python Basics", "Author B", "Programming", 2022, 3));

        // ====== Main Loop ======
        while(true) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Display all books");
            System.out.println("2. Display all employees");
            System.out.println("3. Manager Options");
            System.out.println("4. Exit");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1 -> books.displayAllBooks();

                case 2 -> {
                    System.out.println("=== Employees ===");
                    for(Employee e : allEmployees) e.displayEmployee();
                }

                case 3 -> {
                    System.out.println("=== Manager Menu ===");
                    System.out.println("1. View Librarians");
                    System.out.println("2. Add Librarian");
                    System.out.println("3. Remove Librarian");
                    System.out.println("4. Update Employee Salary");
                    int mChoice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch(mChoice) {
                        case 1 -> manager.viewLibrarians(allEmployees);

                        case 2 -> {
                            System.out.println("Enter id, name, salary for new Librarian:");
                            int id = sc.nextInt(); sc.nextLine();
                            String name = sc.nextLine();
                            double salary = sc.nextDouble();
                            manager.addLibrarian(allEmployees, id, name, salary);
                        }

                        case 3 -> {
                            System.out.println("Enter Librarian ID to remove:");
                            int id = sc.nextInt();
                            manager.removeLibrarian(allEmployees, id);
                        }

                        case 4 -> {
                            System.out.println("Enter Employee ID to update salary:");
                            int id = sc.nextInt();
                            System.out.println("Enter new salary:");
                            double newSalary = sc.nextDouble();

                            boolean found = false;
                            for(Employee e : allEmployees) {
                                if(e.getId() == id) {
                                    e.setSalary(newSalary);  // لازم تضيف setter في Employee class
                                    System.out.println("Salary updated successfully.");
                                    found = true;
                                    break;
                                }
                            }
                            if(!found) System.out.println("Employee not found.");
                        }

                        default -> System.out.println("Invalid choice");
                    }
                }

                case 4 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}

