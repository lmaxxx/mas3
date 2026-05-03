package mas.model.abstractt;

public abstract class StaffMember {

    public String name;
    public String employeeId;
    public double baseSalary;
    public String licenseNumber;

    public StaffMember(String name, String employeeId, double baseSalary, String licenseNumber) {
        this.name = name;
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
        this.licenseNumber = licenseNumber;
    }

    public abstract double calculateMonthlyCost();
}
