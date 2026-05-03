package mas.model.abstractt;

public abstract class StaffMember {

    public String name;
    public double baseSalary;
    public String licenseNumber;

    public StaffMember(String name, double baseSalary, String licenseNumber) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.licenseNumber = licenseNumber;
    }

    public abstract double calculateMonthlyCost();
}
