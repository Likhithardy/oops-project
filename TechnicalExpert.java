public class TechnicalExpert extends Employee {
    public TechnicalExpert(String id, String name, int monthsOfWork, double baseSalary) {
        super(id, name, monthsOfWork, baseSalary);
    }
    @Override
    public String getDesignation() { return "Technical Expert"; }
}
