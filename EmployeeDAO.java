import java.sql.*;

public class EmployeeDAO {

    // Add new employee to the correct table based on role
    public void addEmployee(Employee emp, String role) throws Exception {
        String sql = "";
        switch(role) {
            case "Manager":
                sql = "INSERT INTO Managers(managerid, name, monthsofwork, basesalary) VALUES (?, ?, ?, ?)";
                break;
            case "Technical Expert":
                sql = "INSERT INTO TechnicalExperts(techid, name, monthsofwork, basesalary) VALUES (?, ?, ?, ?)";
                break;
            case "Clerk":java -cp ".;C:\Users\pavan\OneDrive\Desktop\oops project\mysql-connector-j-9.5.0.jar" AppLauncher
                sql = "INSERT INTO Clerks(clerkid, name, monthsofwork, basesalary) VALUES (?, ?, ?, ?)";
                break;
            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }
        try (
            Connection conn = DBConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, emp.id);
            ps.setString(2, emp.name);
            ps.setInt(3, emp.monthsOfWork);
            ps.setDouble(4, emp.baseSalary);
            ps.executeUpdate();
        }
    }

    // Remove employee by ID and role
    public void removeEmployee(String id, String role) throws Exception {
        String sql = "";
        switch (role) {
            case "Manager":
                sql = "DELETE FROM Managers WHERE managerid = ?";
                break;
            case "Technical Expert":
                sql = "DELETE FROM TechnicalExperts WHERE techid = ?";
                break;
            case "Clerk":
                sql = "DELETE FROM Clerks WHERE clerkid = ?";
                break;
            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }
        try (
            Connection conn = DBConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, id);
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new Exception("No employee found with ID: " + id);
            }
        }
    }

    // Update employee salary for a given ID and role
    public void updateSalary(String id, String role, double newSalary) throws Exception {
        String sql = "";
        switch (role) {
            case "Manager":
                sql = "UPDATE Managers SET basesalary = ? WHERE managerid = ?";
                break;
            case "Technical Expert":
                sql = "UPDATE TechnicalExperts SET basesalary = ? WHERE techid = ?";
                break;
            case "Clerk":
                sql = "UPDATE Clerks SET basesalary = ? WHERE clerkid = ?";
                break;
            default:
                throw new IllegalArgumentException("Invalid role: " + role);
        }
        try (
            Connection conn = DBConnector.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setDouble(1, newSalary);
            ps.setString(2, id);
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new Exception("No employee found with ID: " + id);
            }
        }
    }
}
