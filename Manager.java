public class Manager extends Employee {
    public Manager(String id, String name, int monthsOfWork, double baseSalary) {
        super(id, name, monthsOfWork, baseSalary);
    }
    @Override
    public String getDesignation() { return "Manager"; }
}
