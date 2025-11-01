import java.sql.Connection;
import java.sql.PreparedStatement;

public class PayrollService {
    public void generatePayroll(Employee emp, int overtimeHours, double taxPercent, String month) throws Exception {
        double totalSalary = PayrollCalculator.calculateTotalSalary(
            emp.baseSalary, emp.monthsOfWork, overtimeHours, taxPercent
        );
        Connection conn = DBConnector.getConnection();
        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO Payroll(employeeid, employeename, designation, month, basesalary, monthsofwork, overtimehours, taxpercent, totalsalary) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)"
        );
        ps.setString(1, emp.id);
        ps.setString(2, emp.name);
        ps.setString(3, emp.getDesignation());
        ps.setString(4, month);
        ps.setDouble(5, emp.baseSalary);
        ps.setInt(6, emp.monthsOfWork);
        ps.setInt(7, overtimeHours);
        ps.setDouble(8, taxPercent);
        ps.setDouble(9, totalSalary);
        ps.executeUpdate();
        conn.close();
    }
}
