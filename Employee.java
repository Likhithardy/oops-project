public abstract class Employee {
    protected String id;
    protected String name;
    protected int monthsOfWork;
    protected double baseSalary;

    public Employee(String id, String name, int monthsOfWork, double baseSalary) {
        this.id = id;
        this.name = name;
        this.monthsOfWork = monthsOfWork;
        this.baseSalary = baseSalary;
    }
    public abstract String getDesignation();
}