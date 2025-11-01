import javax.swing.*;
import java.awt.*;

public class UpdateSalaryFrame extends JFrame {
    public UpdateSalaryFrame() {
        setTitle("Update Salary");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel lblID = new JLabel("Employee ID:");
        JTextField txtID = new JTextField();

        JLabel lblRole = new JLabel("Role:");
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Manager", "Technical Expert", "Clerk"});

        JLabel lblSalary = new JLabel("New Base Salary:");
        JTextField txtSalary = new JTextField();

        JButton btnUpdate = new JButton("Update");

        add(lblID); add(txtID);
        add(lblRole); add(cmbRole);
        add(lblSalary); add(txtSalary);
        add(new JLabel("")); add(btnUpdate);

        btnUpdate.addActionListener(e -> {
            try {
                String id = txtID.getText().trim();
                String role = cmbRole.getSelectedItem().toString();
                String salaryStr = txtSalary.getText().trim();

                if (id.isEmpty() || salaryStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "All fields are required!");
                    return;
                }
                double salary = Double.parseDouble(salaryStr);
                EmployeeDAO dao = new EmployeeDAO();
                dao.updateSalary(id, role, salary);
                JOptionPane.showMessageDialog(this, "Salary updated successfully!");
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid number for salary!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
