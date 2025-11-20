package Employees;

public class Employee {
    private static int ID=0;
    private int id;
    private String name;
    private String role;
    private double salary;

    Employee(String name,String role,double salary){
        this.id=ID+1;
        this.name=name;
        this.role=role;
        this.salary=salary;
    }

    public int getId(){return id;}
    public String getName(){return name;}
    public String getRole(){return role;}
    public Double getSalary(){return salary;}

    public void setSalary(double salary){
        this.salary=salary;
    }

    public void displayEmployee(){
        System.out.println(id+": "+name+" ("+role+") - Salary "+salary);
    }

    public double calculateSalary(){return salary;}
}
