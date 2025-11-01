public class Clerk extends Employee {
    public Clerk(String id, String name, int monthsOfWork, double baseSalary) {
        super(id, name, monthsOfWork, baseSalary);
    }
    @Override
    public String getDesignation() { return "Clerk"; }
}
