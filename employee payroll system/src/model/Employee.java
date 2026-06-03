public class Employee {
    private int id;
    private String name;
    private String department;
    private double basicSalary;
    private String joinDate;

    // Constructor
    public Employee(int id, String name, String department, double basicSalary, String joinDate) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        this.joinDate = joinDate;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getBasicSalary() { return basicSalary; }
    public String getJoinDate() { return joinDate; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Dept: " + department +
                " | Salary: " + basicSalary + " | Joined: " + joinDate;
    }
}