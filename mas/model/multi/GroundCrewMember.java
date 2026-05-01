package mas.model.multi;

import mas.model.abstractexample.StaffMember;

/**
 * MULTI-INHERITANCE example.
 *
 * Java does not support multiple class inheritance, so we use:
 *   - One concrete parent class  (StaffMember)
 *   - Additional "parent" becomes an interface (IMechanic)
 *
 * Analytical diagram (what we WANT):
 *   GroundCrewMember extends StaffMember, Mechanic
 *
 * Design diagram (what Java ALLOWS):
 *   GroundCrewMember extends StaffMember implements IMechanic
 */
public class GroundCrewMember extends StaffMember implements IMechanic {

    private String mechanicCertification;
    private int repairsCompleted;

    public GroundCrewMember(String name, String employeeId, double salary,
                            String licenseNumber, String mechanicCertification) {
        super(name, employeeId, salary, licenseNumber);
        if (mechanicCertification == null || mechanicCertification.isBlank()) {
            throw new IllegalArgumentException("Mechanic certification is required.");
        }
        this.mechanicCertification = mechanicCertification;
        this.repairsCompleted = 0;
    }

    @Override
    public String getMechanicCertification() { return mechanicCertification; }

    @Override
    public void performRepair(String aircraftCode, String description) {
        repairsCompleted++;
        System.out.println("[Mechanic] " + getName() + " repaired " + aircraftCode + ": " + description
                + " (total repairs: " + repairsCompleted + ")");
    }

    @Override
    public int getRepairsCompleted() { return repairsCompleted; }

    @Override
    public String getRoleDescription() {
        return "GroundCrew | cert=" + mechanicCertification
                + " | repairs=" + repairsCompleted;
    }
}
