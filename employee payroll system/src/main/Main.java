import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PayrollService service = new PayrollService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== 💼 Employee Payroll System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Payslip");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();
                    System.out.print("Enter Basic Salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter Join Date (YYYY-MM-DD): ");
                    String joinDate = scanner.nextLine();
                    service.addEmployee(new Employee(0, name, dept, salary, joinDate));
                }
                case 2 -> service.displayAll();
                case 3 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    service.printPayslip(id);
                }
                case 4 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    System.out.print("Enter New Salary: ");
                    double salary = scanner.nextDouble();
                    service.updateSalary(id, salary);
                }
                case 5 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    service.deleteEmployee(id);
                }
                case 6 -> {
                    System.out.println("👋 Goodbye!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("❌ Invalid option!");
            }
        }
    }
}