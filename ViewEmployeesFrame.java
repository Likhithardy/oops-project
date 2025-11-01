import java.awt.*;
import java.sql.*;
import java.util.Vector;
import javax.swing.*;

public class ViewEmployeesFrame extends JFrame {
    public ViewEmployeesFrame() {
        setTitle("All Employees");
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Table columns (for all roles)
        String[] columns = {"ID", "Name", "Role", "Months of Work", "Base Salary"};

        // Data holder
        Vector<String[]> data = new Vector<>();

        try {
            Connection conn = DBConnector.getConnection();

            // Query Managers
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT managerid AS id, name, 'Manager' AS role, monthsofwork, basesalary FROM Managers");
            while(rs.next()) {
                data.add(new String[]{
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getString("monthsofwork"),
                    rs.getString("basesalary")
                });
            }

            // Query Technical Experts
            rs = st.executeQuery("SELECT techid AS id, name, 'Technical Expert' AS role, monthsofwork, basesalary FROM TechnicalExperts");
            while(rs.next()) {
                data.add(new String[]{
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getString("monthsofwork"),
                    rs.getString("basesalary")
                });
            }

            // Query Clerks
            rs = st.executeQuery("SELECT clerkid AS id, name, 'Clerk' AS role, monthsofwork, basesalary FROM Clerks");
            while(rs.next()) {
                data.add(new String[]{
                    rs.getString("id"),
                    rs.getString("name"),
                    rs.getString("role"),
                    rs.getString("monthsofwork"),
                    rs.getString("basesalary")
                });
            }

            // Build Table Model
            String[][] arrData = data.toArray(new String[0][]);
            JTable table = new JTable(arrData, columns);
            JScrollPane pane = new JScrollPane(table);
            add(pane, BorderLayout.CENTER);

            st.close(); conn.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading employees: " + ex.getMessage());
        }
    }
}
