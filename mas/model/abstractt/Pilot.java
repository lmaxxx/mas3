package mas.model.abstractt;

public class Pilot extends StaffMember {

    public int flightHours;
    public double hourlyRate;

    public Pilot(String name, String employeeId, double baseSalary, String licenseNumber,
                 int flightHours, double hourlyRate) {
        super(name, employeeId, baseSalary, licenseNumber);
        this.flightHours = flightHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateMonthlyCost() {
        return baseSalary + flightHours * hourlyRate;
    }
}
