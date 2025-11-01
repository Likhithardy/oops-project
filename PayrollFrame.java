import java.awt.*;
import java.sql.*;
import java.util.Vector;
import javax.swing.*;

public class PayrollFrame extends JFrame {
    public PayrollFrame(int defaultTabIndex) {
        setTitle("Payroll");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        // --- Tab 1: Generate Payroll ---
        JPanel genPanel = new JPanel(new GridLayout(7,2,10,10));
        JTextField txtEmpID = new JTextField();
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Manager", "Technical Expert", "Clerk"});
        JTextField txtMonth = new JTextField();
        JTextField txtOvertime = new JTextField();
        JTextField txtTax = new JTextField();
        JButton btnGenerate = new JButton("Generate Payroll");

        genPanel.add(new JLabel("Employee ID:")); genPanel.add(txtEmpID);
        genPanel.add(new JLabel("Role:")); genPanel.add(cmbRole);
        genPanel.add(new JLabel("Month:")); genPanel.add(txtMonth);
        genPanel.add(new JLabel("Overtime Hours:")); genPanel.add(txtOvertime);
        genPanel.add(new JLabel("Tax Percent:")); genPanel.add(txtTax);
        genPanel.add(new JLabel("")); genPanel.add(btnGenerate);

        btnGenerate.addActionListener(e -> {
            try {
                String id = txtEmpID.getText().trim();
                String role = cmbRole.getSelectedItem().toString();
                String month = txtMonth.getText().trim();
                int overtime = Integer.parseInt(txtOvertime.getText().trim());
                double tax = Double.parseDouble(txtTax.getText().trim());

                Employee emp = getEmployeeByIdAndRole(id, role);
                if (emp == null) {
                    JOptionPane.showMessageDialog(this, "Employee not found!");
                    return;
                }
                PayrollService service = new PayrollService();
                service.generatePayroll(emp, overtime, tax, month);
                JOptionPane.showMessageDialog(this, "Payroll generated and saved successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        tabs.addTab("Generate Payroll", genPanel);

        // --- Tab 2: View Payroll Records ---
        JPanel viewPanel = new JPanel(new BorderLayout());
        String[] columns = {"Payroll ID", "Emp ID", "Name", "Role", "Month", "Base Salary", "Months Worked", "Overtime", "Tax%", "Total Salary"};
        Vector<String[]> data = new Vector<>();

        try {
            Connection conn = DBConnector.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Payroll");
            while(rs.next()) {
                data.add(new String[]{
                    String.valueOf(rs.getInt("payrollid")),
                    rs.getString("employeeid"),
                    rs.getString("employeename"),
                    rs.getString("designation"),
                    rs.getString("month"),
                    String.valueOf(rs.getDouble("basesalary")),
                    String.valueOf(rs.getInt("monthsofwork")),
                    String.valueOf(rs.getInt("overtimehours")),
                    String.valueOf(rs.getDouble("taxpercent")),
                    String.valueOf(rs.getDouble("totalsalary"))
                });
            }
            String[][] arrData = data.toArray(new String[0][]);
            JTable table = new JTable(arrData, columns);
            viewPanel.add(new JScrollPane(table), BorderLayout.CENTER);
            conn.close();
        } catch(Exception ex) {
            viewPanel.add(new JLabel("Error loading payroll records: " + ex.getMessage()), BorderLayout.CENTER);
        }

        tabs.addTab("View Payroll", viewPanel);

        add(tabs, BorderLayout.CENTER);
        tabs.setSelectedIndex(defaultTabIndex);
    }

    // Helper to fetch employee from DB
    private Employee getEmployeeByIdAndRole(String id, String role) throws Exception {
        Connection conn = DBConnector.getConnection();
        String sql = "";
        Employee emp = null;
        switch (role) {
            case "Manager":
                sql = "SELECT * FROM Managers WHERE managerid = ?";
                break;
            case "Technical Expert":
                sql = "SELECT * FROM TechnicalExperts WHERE techid = ?";
                break;
            case "Clerk":
                sql = "SELECT * FROM Clerks WHERE clerkid = ?";
                break;
        }
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                int months = rs.getInt("monthsofwork");
                double salary = rs.getDouble("basesalary");
                if (role.equals("Manager")) emp = new Manager(id, name, months, salary);
                else if (role.equals("Technical Expert")) emp = new TechnicalExpert(id, name, months, salary);
                else emp = new Clerk(id, name, months, salary);
            }
            rs.close();
        }
        conn.close();
        return emp;
    }
}
