public class PayrollCalculator {
    public static double calculateTotalSalary(double baseSalary, int monthsOfWork, int overtimeHours, double taxPercent) {
        double bonus = 1000 * monthsOfWork;
        double overtimePay = overtimeHours * 200;
        double gross = baseSalary + bonus + overtimePay;
        double tax = (taxPercent / 100.0) * gross;
        return gross - tax;
    }
}
