import java.awt.*;
import javax.swing.*;

public class MainMenuFrame extends JFrame {
    public MainMenuFrame() {
        setTitle("Payroll Management - Main Menu");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        JButton addBtn = new JButton("Add Employee");
        JButton removeBtn = new JButton("Remove Employee");
        JButton updateBtn = new JButton("Update Base Salary");
        JButton viewBtn = new JButton("View Employees");
        JButton genPayrollBtn = new JButton("Generate Payroll");
        JButton viewPayrollBtn = new JButton("View Payroll");

        // Add employee frame
        addBtn.addActionListener(e -> {
            AddEmployeeFrame addFrame = new AddEmployeeFrame();
            addFrame.setVisible(true);
        });

        // Remove employee frame
        removeBtn.addActionListener(e -> {
            RemoveEmployeeFrame remFrame = new RemoveEmployeeFrame();
            remFrame.setVisible(true);
        });

        // Update salary frame
        updateBtn.addActionListener(e -> {
            UpdateSalaryFrame updateFrame = new UpdateSalaryFrame();
            updateFrame.setVisible(true);
        });

        // View employees frame
        viewBtn.addActionListener(e -> {
            ViewEmployeesFrame vframe = new ViewEmployeesFrame();
            vframe.setVisible(true);
        });

        // Generate payroll frame (shows "Generate Payroll" tab)
        genPayrollBtn.addActionListener(e -> {
            PayrollFrame payrollFrame = new PayrollFrame(0); // tab 0: generate
            payrollFrame.setVisible(true);
        });

        // View payroll frame (shows "View Payroll" tab)
        viewPayrollBtn.addActionListener(e -> {
            PayrollFrame payrollFrame = new PayrollFrame(1); // tab 1: view
            payrollFrame.setVisible(true);
        });

        panel.add(addBtn);
        panel.add(removeBtn);
        panel.add(updateBtn);
        panel.add(viewBtn);
        panel.add(genPayrollBtn);
        panel.add(viewPayrollBtn);

        add(panel);
    }
}
