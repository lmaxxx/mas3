package mas.model.abstractexample;

/**
 * ABSTRACT INHERITANCE (concrete child #2) + DISJOINT INHERITANCE example.
 *
 * A FlightAttendant is a concrete subclass of StaffMember.
 * DISJOINT: a FlightAttendant cannot simultaneously be a Pilot.
 */
public class FlightAttendant extends StaffMember {

    private String[] certifiedLanguages;
    private int seniorityLevel;   // 1 = junior, 5 = senior

    public FlightAttendant(String name, String employeeId, double salary,
                           String licenseNumber, String[] certifiedLanguages, int seniorityLevel) {
        super(name, employeeId, salary, licenseNumber);
        if (certifiedLanguages == null || certifiedLanguages.length == 0) {
            throw new IllegalArgumentException("Must certify at least one language.");
        }
        if (seniorityLevel < 1 || seniorityLevel > 5) {
            throw new IllegalArgumentException("Seniority level must be between 1 and 5.");
        }
        this.certifiedLanguages = certifiedLanguages.clone();
        this.seniorityLevel = seniorityLevel;
    }

    public String[] getCertifiedLanguages() { return certifiedLanguages.clone(); }
    public int getSeniorityLevel()           { return seniorityLevel; }

    public boolean speaksLanguage(String language) {
        for (String lang : certifiedLanguages) {
            if (lang.equalsIgnoreCase(language)) return true;
        }
        return false;
    }

    @Override
    public String getRoleDescription() {
        return "FlightAttendant | seniority=" + seniorityLevel
                + " | languages=" + String.join(", ", certifiedLanguages);
    }
}
