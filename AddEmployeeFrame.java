import java.awt.*;
import javax.swing.*;

public class AddEmployeeFrame extends JFrame {
    public AddEmployeeFrame() {
        setTitle("Add Employee");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6,2,10,10));

        JLabel lblID = new JLabel("ID:");
        JTextField txtID = new JTextField();

        JLabel lblName = new JLabel("Name:");
        JTextField txtName = new JTextField();

        JLabel lblRole = new JLabel("Role:");
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Manager", "Technical Expert", "Clerk"});

        JLabel lblMonths = new JLabel("Months of Work:");
        JTextField txtMonths = new JTextField();

        JLabel lblSalary = new JLabel("Base Salary:");
        JTextField txtSalary = new JTextField();

        JButton btnAdd = new JButton("Add");

        add(lblID); add(txtID);
        add(lblName); add(txtName);
        add(lblRole); add(cmbRole);
        add(lblMonths); add(txtMonths);
        add(lblSalary); add(txtSalary);
        add(new JLabel("")); add(btnAdd);

        btnAdd.addActionListener(e -> {
            try {
                String id = txtID.getText().trim();
                String name = txtName.getText().trim();
                String role = cmbRole.getSelectedItem().toString();
                String monthsStr = txtMonths.getText().trim();
                String salaryStr = txtSalary.getText().trim();

                if (id.isEmpty() || name.isEmpty() || monthsStr.isEmpty() || salaryStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required!");
                    return;
                }
                int months = Integer.parseInt(monthsStr);
                double salary = Double.parseDouble(salaryStr);

                Employee emp;
                if (role.equals("Manager")) {
                    emp = new Manager(id, name, months, salary);
                } else if (role.equals("Technical Expert")) {
                    emp = new TechnicalExpert(id, name, months, salary);
                } else {
                    emp = new Clerk(id, name, months, salary);
                }
                EmployeeDAO dao = new EmployeeDAO();
                dao.addEmployee(emp, role);
                JOptionPane.showMessageDialog(this, "Employee added successfully!");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid numbers for months and salary!");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
