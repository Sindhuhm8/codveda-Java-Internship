import java.util.ArrayList;
import java.util.Scanner;

// Employee class
class Employee {
    private int id;
    private String name;
    private double salary;
    private String position;

    public Employee(int id, String name, double salary, String position) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.position = position;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public String getPosition() { return position; }

    public void setName(String name) { this.name = name; }
    public void setSalary(double salary) { this.salary = salary; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Salary: " + salary + " | Position: " + position;
    }
}

// Employee Management System
public class EmployeeManagementSystem {
    private ArrayList<Employee> employees = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = getIntInput();
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addEmployee() {
        System.out.print("Enter ID: ");
        int id = getIntInput();
        System.out.print("Enter Name: ");
        String name = scanner.next();
        System.out.print("Enter Salary: ");
        double salary = getDoubleInput();
        System.out.print("Enter Position: ");
        String position = scanner.next();

        employees.add(new Employee(id, name, salary, position));
        System.out.println("Employee added successfully!");
    }

    private void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        }
    }

    private void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = getIntInput();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                System.out.print("Enter new Name: ");
                emp.setName(scanner.next());
                System.out.print("Enter new Salary: ");
                emp.setSalary(getDoubleInput());
                System.out.print("Enter new Position: ");
                emp.setPosition(scanner.next());
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    private void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = getIntInput();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                employees.remove(emp);
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }

    // Helper methods to handle input errors
    private int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a valid salary.");
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static void main(String[] args) {
        new EmployeeManagementSystem().start();
    }
}
