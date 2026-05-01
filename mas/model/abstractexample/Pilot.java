package mas.model.abstractexample;

/**
 * ABSTRACT INHERITANCE (concrete child #1) + DISJOINT INHERITANCE example.
 *
 * A Pilot is a concrete subclass of StaffMember.
 * DISJOINT: a Pilot can only ever be a Pilot — not simultaneously a FlightAttendant.
 */
public class Pilot extends StaffMember {

    private String licenseRating;
    private int maxMonthlyFlightHours;
    private int currentMonthlyHours;

    public Pilot(String name, String employeeId, double salary, String licenseNumber,
                 String licenseRating, int maxMonthlyFlightHours) {
        super(name, employeeId, salary, licenseNumber);
        if (maxMonthlyFlightHours <= 0) {
            throw new IllegalArgumentException("Max monthly flight hours must be positive.");
        }
        this.licenseRating = licenseRating;
        this.maxMonthlyFlightHours = maxMonthlyFlightHours;
        this.currentMonthlyHours = 0;
    }

    public void logFlightHours(int hours) {
        if (hours < 0) throw new IllegalArgumentException("Cannot log negative hours.");
        if (currentMonthlyHours + hours > maxMonthlyFlightHours) {
            throw new IllegalStateException(
                "Adding " + hours + "h would exceed monthly limit of " + maxMonthlyFlightHours + "h.");
        }
        this.currentMonthlyHours += hours;
    }

    public void resetMonthlyHours()        { this.currentMonthlyHours = 0; }
    public String getLicenseRating()       { return licenseRating; }
    public int getMaxMonthlyFlightHours()  { return maxMonthlyFlightHours; }
    public int getCurrentMonthlyHours()    { return currentMonthlyHours; }
    public int getRemainingHours()         { return maxMonthlyFlightHours - currentMonthlyHours; }

    @Override
    public String getRoleDescription() {
        return "Pilot | rating=" + licenseRating
                + " | hours=" + currentMonthlyHours + "/" + maxMonthlyFlightHours;
    }
}
