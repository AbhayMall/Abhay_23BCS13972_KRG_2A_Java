import java.util.*;
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

public class Employee{
    private HashMap<Integer, String> employeeMap = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        employeeMap.put(id, name);
        System.out.println("Employee added successfully!");
    }

    public void getEmployee() {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        try {
            if (!employeeMap.containsKey(id)) {
                throw new EmployeeNotFoundException("Error: Employee ID not found!");
            }
            System.out.println("Name for ID " + id + ": " + employeeMap.get(id));
        } catch (EmployeeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayEmployees() {
        if (employeeMap.isEmpty()) {
            System.out.println("No employees in the map!");
        } else {
            System.out.println("Employee List:");
            for (Map.Entry<Integer, String> entry : employeeMap.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    public static void main(String[] args) {
        Employee em = new Employee();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Retrieve Employee by ID");
            System.out.println("3. Display All Employees");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    em.addEmployee();
                    break;
                case 2:
                    em.getEmployee();
                    break;
                case 3:
                    em.displayEmployees();
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
    }
}
