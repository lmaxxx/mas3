package mas.model.abstractexample;

/**
 * ABSTRACT INHERITANCE example.
 *
 * Abstract parent class — cannot be instantiated directly.
 * Has at least two concrete child classes (Pilot, FlightAttendant).
 */
public abstract class StaffMember {

    private String name;
    private String employeeId;
    private double salary;
    private String licenseNumber;

    protected StaffMember(String name, String employeeId, double salary, String licenseNumber) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Staff member name cannot be empty.");
        }
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
        this.licenseNumber = licenseNumber;
    }

    public String getName()          { return name; }
    public String getEmployeeId()    { return employeeId; }
    public double getSalary()        { return salary; }
    public String getLicenseNumber() { return licenseNumber; }

    public abstract String getRoleDescription();

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + employeeId + "] " + name
                + " | salary=" + salary + " | " + getRoleDescription();
    }
}
