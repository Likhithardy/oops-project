import javax.swing.*;
import java.awt.*;

public class RemoveEmployeeFrame extends JFrame {
    public RemoveEmployeeFrame() {
        setTitle("Remove Employee");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3,2,10,10));

        JLabel lblID = new JLabel("Employee ID:");
        JTextField txtID = new JTextField();
        JLabel lblRole = new JLabel("Role:");
        JComboBox<String> cmbRole = new JComboBox<>(new String[]{"Manager", "Technical Expert", "Clerk"});

        JButton btnRemove = new JButton("Remove");

        add(lblID); add(txtID);
        add(lblRole); add(cmbRole);
        add(new JLabel("")); add(btnRemove);

        btnRemove.addActionListener(e -> {
            try {
                String id = txtID.getText().trim();
                String role = cmbRole.getSelectedItem().toString();
                if (id.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter an Employee ID.");
                    return;
                }
                EmployeeDAO dao = new EmployeeDAO();
                dao.removeEmployee(id, role);
                JOptionPane.showMessageDialog(this, "Employee removed successfully!");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
