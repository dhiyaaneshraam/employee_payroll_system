import java.util.List;

public class PayrollService {

    private EmployeeRepository repository = new EmployeeRepository();

    public void addEmployee(Employee e) {
        repository.addEmployee(e);
    }

    public void displayAll() {
        List<Employee> list = repository.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        System.out.println("\n📋 All Employees:");
        list.forEach(e -> System.out.println(e));
    }

    public double calculateHRA(double basicSalary) {
        return basicSalary * 0.40;
    }

    public double calculateDA(double basicSalary) {
        return basicSalary * 0.20;
    }

    public double calculatePF(double basicSalary) {
        return basicSalary * 0.12;
    }

    public double calculateTax(double grossSalary) {
        return grossSalary > 50000 ? grossSalary * 0.10 : 0;
    }

    public double calculateNetPay(double basicSalary) {
        double hra = calculateHRA(basicSalary);
        double da = calculateDA(basicSalary);
        double gross = basicSalary + hra + da;
        double pf = calculatePF(basicSalary);
        double tax = calculateTax(gross);
        return gross - pf - tax;
    }

    public void printPayslip(int id) {
        Employee e = repository.getEmployeeById(id);
        if (e == null) {
            System.out.println("❌ Employee not found!");
            return;
        }
        double basic = e.getBasicSalary();
        double hra = calculateHRA(basic);
        double da = calculateDA(basic);
        double gross = basic + hra + da;
        double pf = calculatePF(basic);
        double tax = calculateTax(gross);
        double netPay = calculateNetPay(basic);

        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("         💼 EMPLOYEE PAYSLIP         ");
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("  Name       : %s%n", e.getName());
        System.out.printf("  Department : %s%n", e.getDepartment());
        System.out.printf("  Join Date  : %s%n", e.getJoinDate());
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("  Basic Salary : ₹%.2f%n", basic);
        System.out.printf("  HRA (40%%)    : ₹%.2f%n", hra);
        System.out.printf("  DA  (20%%)    : ₹%.2f%n", da);
        System.out.printf("  Gross Salary : ₹%.2f%n", gross);
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("  PF  (12%%)    : ₹%.2f%n", pf);
        System.out.printf("  Tax (10%%)    : ₹%.2f%n", tax);
        System.out.println("╠══════════════════════════════════╣");
        System.out.printf("  NET PAY      : ₹%.2f%n", netPay);
        System.out.println("╚══════════════════════════════════╝");
    }

    public void updateSalary(int id, double newSalary) {
        repository.updateSalary(id, newSalary);
    }

    public void deleteEmployee(int id) {
        repository.deleteEmployee(id);
    }
}