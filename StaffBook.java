import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

class Employee {
    private String empId;
    private String name;
    private String department;
    private String role;
    private double salary;

    public Employee(String empId, String name, String department, String role, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.role = role;
        this.salary = salary;
    }

    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getRole() { return role; }
    public double getSalary() { return salary; }

    public void setRole(String role) { this.role = role; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-15s | Dept: %-10s | Role: %-15s | Salary: ₹%.2f",
                empId, name, department, role, salary);
    }
}

class StaffDirectory {
    private Map<String, Employee> employeeMap = new HashMap<>();
    private Set<String> departments = new HashSet<>();
    private List<String> activityLogs = new ArrayList<>();

    private void logAction(String message) {
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        activityLogs.add("[" + time + "] " + message);
    }

    public void addEmployee(String id, String name, String dept, String role, double salary) {
        if (employeeMap.containsKey(id)) {
            System.out.println("Error: Employee ID already exists!");
            return;
        }
        Employee emp = new Employee(id, name, dept, role, salary);
        employeeMap.put(id, emp);
        departments.add(dept);
        logAction("ADDED: " + name + " (" + id + ") joined " + dept + " as " + role);
        System.out.println("Employee added to StaffBook!");
    }

    public void updateSalary(String id, double newSalary) {
        Employee emp = employeeMap.get(id);
        if (emp == null) {
            System.out.println("Employee not found!");
            return;
        }
        double oldSalary = emp.getSalary();
        emp.setSalary(newSalary);
        logAction("SALARY UPDATED: " + emp.getName() + " (" + id + ") ₹" + oldSalary + " -> ₹" + newSalary);
        System.out.println("Salary updated successfully!");
    }

    public void searchEmployee(String id) {
        Employee emp = employeeMap.get(id);
        if (emp != null) {
            System.out.println("\n--- StaffBook Record ---");
            System.out.println(emp);
        } else {
            System.out.println("No employee found with ID: " + id);
        }
    }

    public void removeEmployee(String id) {
        Employee removed = employeeMap.remove(id);
        if (removed != null) {
            logAction("REMOVED: " + removed.getName() + " (" + id + ") removed from StaffBook.");
            System.out.println("Employee record removed.");
        } else {
            System.out.println("Employee not found!");
        }
    }

    public void displayAllEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("StaffBook is currently empty.");
            return;
        }
        System.out.println("\n=== StaffBook Directory (" + employeeMap.size() + " Employees) ===");
        for (Employee emp : employeeMap.values()) {
            System.out.println(emp);
        }
        System.out.println("Departments (HashSet): " + departments + "\n");
    }

    public void printLogs() {
        System.out.println("\n=== StaffBook Activity Log (ArrayList) ===");
        for (String log : activityLogs) {
            System.out.println("  " + log);
        }
        System.out.println("==========================================\n");
    }
}

public class StaffBook {
    public static void main(String[] args) {
        StaffDirectory directory = new StaffDirectory();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        directory.addEmployee("EMP101", "Aarav Sharma", "Engineering", "Java Developer", 65000);
        directory.addEmployee("EMP102", "Priya Patel", "HR", "HR Manager", 58000);

        while (running) {
            System.out.println("\n=== STAFFBOOK - EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Employee");
            System.out.println("2. Search Employee by ID");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. View All Employees & Departments");
            System.out.println("6. View Activity Logs");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID (e.g., EMP103): ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Full Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();
                    System.out.print("Enter Role: ");
                    String role = scanner.nextLine();
                    System.out.print("Enter Monthly Salary (₹): ");
                    double salary = scanner.nextDouble();
                    directory.addEmployee(id, name, dept, role, salary);
                    break;
                case 2:
                    System.out.print("Enter Employee ID to search: ");
                    directory.searchEmployee(scanner.nextLine());
                    break;
                case 3:
                    System.out.print("Enter Employee ID: ");
                    String salId = scanner.nextLine();
                    System.out.print("Enter New Salary (₹): ");
                    directory.updateSalary(salId, scanner.nextDouble());
                    break;
                case 4:
                    System.out.print("Enter Employee ID to remove: ");
                    directory.removeEmployee(scanner.nextLine());
                    break;
                case 5:
                    directory.displayAllEmployees();
                    break;
                case 6:
                    directory.printLogs();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting StaffBook. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        scanner.close();
    }
}
