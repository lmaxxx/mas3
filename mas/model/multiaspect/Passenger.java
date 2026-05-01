package mas.model.multiaspect;

import java.io.Serializable;

/**
 * MULTI-ASPECT INHERITANCE example.
 *
 * A Passenger has TWO independent classification axes:
 *
 *   Axis 1 — Loyalty tier:
 *       StandardPassenger | SilverPassenger | GoldPassenger
 *
 *   Axis 2 — Passenger needs:
 *       RegularPassenger | UnaccompaniedMinor | PassengerWithDisability
 *
 * Java cannot represent this cleanly with inheritance alone, so we use COMPOSITION:
 *   - The Passenger class holds one LoyaltyStatus object (axis 1)
 *   - The Passenger class holds one NeedsProfile object (axis 2)
 *
 * This lets a single object be simultaneously "Gold + UnaccompaniedMinor"
 * without creating 6 subclasses.
 */
public class Passenger {

    private String name;
    private String passportNumber;

    private LoyaltyStatus loyaltyStatus;
    private NeedsProfile needsProfile;

    public Passenger(String name, String passportNumber) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required.");
        if (passportNumber == null || passportNumber.isBlank()) throw new IllegalArgumentException("Passport number required.");
        this.name = name;
        this.passportNumber = passportNumber;
        this.loyaltyStatus = new StandardStatus();
        this.needsProfile  = new RegularNeeds();
    }

    public void upgradeTo(LoyaltyStatus newStatus) {
        if (newStatus == null) throw new IllegalArgumentException("Loyalty status cannot be null.");
        this.loyaltyStatus = newStatus;
    }

    public void setNeedsProfile(NeedsProfile profile) {
        if (profile == null) throw new IllegalArgumentException("Needs profile cannot be null.");
        this.needsProfile = profile;
    }

    public boolean isGoldMember()    { return loyaltyStatus instanceof GoldStatus; }
    public boolean isSilverMember()  { return loyaltyStatus instanceof SilverStatus; }
    public boolean needsAssistance() { return needsProfile.requiresSpecialAssistance(); }

    public String getName()           { return name; }
    public String getPassportNumber() { return passportNumber; }
    public LoyaltyStatus getLoyaltyStatus() { return loyaltyStatus; }
    public NeedsProfile getNeedsProfile()   { return needsProfile; }

    @Override
    public String toString() {
        return "Passenger[" + passportNumber + "] " + name
                + " | loyalty=" + loyaltyStatus.getTierName()
                + " | needs=" + needsProfile.getProfileName();
    }

    // =========================================================
    //  AXIS 1: Loyalty status hierarchy
    // =========================================================

    public abstract static class LoyaltyStatus implements Serializable {
        public abstract String getTierName();
        public abstract int getBonusMilesPercent();
        public abstract boolean hasLoungeAccess();
    }

    public static class StandardStatus extends LoyaltyStatus {
        @Override public String getTierName()        { return "Standard"; }
        @Override public int getBonusMilesPercent()  { return 0; }
        @Override public boolean hasLoungeAccess()   { return false; }
    }

    public static class SilverStatus extends LoyaltyStatus {
        private int milesAccumulated;
        public SilverStatus(int milesAccumulated) { this.milesAccumulated = milesAccumulated; }
        @Override public String getTierName()        { return "Silver"; }
        @Override public int getBonusMilesPercent()  { return 25; }
        @Override public boolean hasLoungeAccess()   { return false; }
        public int getMilesAccumulated()             { return milesAccumulated; }
    }

    public static class GoldStatus extends LoyaltyStatus {
        private int milesAccumulated;
        private boolean dedicatedCheckIn;
        public GoldStatus(int milesAccumulated) {
            this.milesAccumulated = milesAccumulated;
            this.dedicatedCheckIn = true;
        }
        @Override public String getTierName()        { return "Gold"; }
        @Override public int getBonusMilesPercent()  { return 50; }
        @Override public boolean hasLoungeAccess()   { return true; }
        public boolean hasDedicatedCheckIn()         { return dedicatedCheckIn; }
        public int getMilesAccumulated()             { return milesAccumulated; }
    }

    // =========================================================
    //  AXIS 2: Passenger needs hierarchy
    // =========================================================

    public abstract static class NeedsProfile implements Serializable {
        public abstract String getProfileName();
        public abstract boolean requiresSpecialAssistance();
        public abstract String getHandlingNotes();
    }

    public static class RegularNeeds extends NeedsProfile {
        @Override public String getProfileName()             { return "Regular"; }
        @Override public boolean requiresSpecialAssistance() { return false; }
        @Override public String getHandlingNotes()           { return "Standard boarding procedure."; }
    }

    public static class UnaccompaniedMinorNeeds extends NeedsProfile {
        private int age;
        private String guardianName;
        private String guardianContact;

        public UnaccompaniedMinorNeeds(int age, String guardianName, String guardianContact) {
            if (age < 5 || age > 14) throw new IllegalArgumentException("UM age must be 5-14.");
            this.age = age;
            this.guardianName = guardianName;
            this.guardianContact = guardianContact;
        }

        @Override public String getProfileName()             { return "UnaccompaniedMinor"; }
        @Override public boolean requiresSpecialAssistance() { return true; }
        @Override public String getHandlingNotes() {
            return "UM age " + age + ". Guardian: " + guardianName + " (" + guardianContact + "). Escort required.";
        }
        public int getAge()             { return age; }
        public String getGuardianName() { return guardianName; }
    }

    public static class DisabilityNeeds extends NeedsProfile {
        private String assistanceType;
        private boolean requiresWheelchair;

        public DisabilityNeeds(String assistanceType, boolean requiresWheelchair) {
            if (assistanceType == null || assistanceType.isBlank()) {
                throw new IllegalArgumentException("Assistance type is required.");
            }
            this.assistanceType = assistanceType;
            this.requiresWheelchair = requiresWheelchair;
        }

        @Override public String getProfileName()             { return "PassengerWithDisability"; }
        @Override public boolean requiresSpecialAssistance() { return true; }
        @Override public String getHandlingNotes() {
            return "Assistance: " + assistanceType
                    + (requiresWheelchair ? " | Wheelchair required at gate." : "");
        }
        public boolean requiresWheelchair() { return requiresWheelchair; }
        public String getAssistanceType()   { return assistanceType; }
    }
}
