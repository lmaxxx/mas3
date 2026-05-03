package mas.model.abstractt;

public class FlightAttendant extends StaffMember {

    private static final double ALLOWANCE_SURCHARGE = 1.15;

    public int flightHours;
    public double flightAllowance;

    public FlightAttendant(String name, String employeeId, double baseSalary, String licenseNumber,
                           int flightHours, double flightAllowance) {
        super(name, employeeId, baseSalary, licenseNumber);
        this.flightHours = flightHours;
        this.flightAllowance = flightAllowance;
    }

    @Override
    public double calculateMonthlyCost() {
        return baseSalary + flightHours * flightAllowance * ALLOWANCE_SURCHARGE;
    }
}
