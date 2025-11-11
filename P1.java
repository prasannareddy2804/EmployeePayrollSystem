package practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [name=" + name + ", id=" + id + ", salary=" + calculateSalary() + "]";
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class PayrollSystem {
    private List<Employee> employeeList;

    public PayrollSystem() {
        employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public void removeEmployee(int id) {
        Employee employeeToRemove = null;
        for (Employee employee : employeeList) {
            if (employee.getId() == id) {
                employeeToRemove = employee;
                break;
            }
        }
        if (employeeToRemove != null) {
            employeeList.remove(employeeToRemove);
        }
    }

    public void displayEmployees() {
        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }
}

public class P1 {
    public static void main(String[] args) {
    	 Scanner scanner = new Scanner(System.in);
         PayrollSystem payrollSystem = new PayrollSystem();

         System.out.print("Enter number of employees to add: ");
         int numEmployees = scanner.nextInt();
         scanner.nextLine(); // consume newline

         for (int i = 0; i < numEmployees; i++) {
             System.out.println("\nEnter details for Employee " + (i + 1));
             System.out.print("Enter employee type (full/part): ");
             String type = scanner.nextLine().trim().toLowerCase();

    	System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter ID: ");
        int id = scanner.nextInt();

        if (type.equals("full")) {
            System.out.print("Enter monthly salary: ");
            double salary = scanner.nextDouble();
            payrollSystem.addEmployee(new FullTimeEmployee(name, id, salary));
        } else if (type.equals("part")) {
            System.out.print("Enter hours worked: ");
            int hours = scanner.nextInt();
            System.out.print("Enter hourly rate: ");
            double rate = scanner.nextDouble();
            payrollSystem.addEmployee(new PartTimeEmployee(name, id, hours, rate));
        } else {
            System.out.println("Invalid employee type. Skipping...");
        }
        scanner.nextLine(); // consume newline
    }

    System.out.println("\nAll Employee Details:");
    payrollSystem.displayEmployees();

    System.out.print("\nEnter ID of employee to remove: ");
    int removeId = scanner.nextInt();
    payrollSystem.removeEmployee(removeId);

    System.out.println("\nRemaining Employee Details:");
    payrollSystem.displayEmployees();

    scanner.close();

    }
}
