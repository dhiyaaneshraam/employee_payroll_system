import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    public void addEmployee(Employee e) {
        String sql = "INSERT INTO employees (name, department, basic_salary, join_date) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getBasicSalary());
            ps.setString(4, e.getJoinDate());
            ps.executeUpdate();
            System.out.println("✅ Employee added!");
        } catch (SQLException ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("basic_salary"),
                        rs.getString("join_date")
                ));
            }
        } catch (SQLException ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
        return list;
    }

    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employees WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("department"),
                        rs.getDouble("basic_salary"),
                        rs.getString("join_date")
                );
            }
        } catch (SQLException ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
        return null;
    }

    public void updateSalary(int id, double newSalary) {
        String sql = "UPDATE employees SET basic_salary = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("✅ Salary updated!");
        } catch (SQLException ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Employee deleted!");
        } catch (SQLException ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
    }
}