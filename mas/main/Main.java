package mas.main;

import mas.model.abstractexample.FlightAttendant;
import mas.model.abstractexample.Pilot;
import mas.model.abstractexample.StaffMember;
import mas.model.dynamic.CompletedFlight;
import mas.model.dynamic.DepartedFlight;
import mas.model.dynamic.ScheduledFlight;
import mas.model.multi.GroundCrewMember;
import mas.model.multi.IMechanic;
import mas.model.multiaspect.Passenger;
import mas.model.overlapping.Aircraft;

import java.time.LocalDateTime;

/**
 * MP3 Demo — runs all six inheritance types and prints results.
 */
public class Main {

    public static void main(String[] args) {
        try {
            demoAbstractInheritance();
            demoDisjointInheritance();
            demoOverlappingInheritance();
            demoDynamicInheritance();
            demoMultiInheritance();
            demoMultiAspectInheritance();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // =========================================================
    //  1. ABSTRACT INHERITANCE
    //     StaffMember (abstract) → Pilot, FlightAttendant
    // =========================================================
    static void demoAbstractInheritance() {
        System.out.println("\n========== 1. ABSTRACT INHERITANCE ==========");
        System.out.println("StaffMember is abstract — cannot do: new StaffMember(...)");
        System.out.println("Must use a concrete subclass:\n");

        Pilot captain = new Pilot(
                "Anna Kowalska", "EMP-001", 15000.0, "LIC-PL-001", "ATPL", 90);
        FlightAttendant attendant = new FlightAttendant(
                "Marek Wiśniewski", "EMP-002", 6000.0, "LIC-FA-001",
                new String[]{"Polish", "English", "German"}, 3);

        System.out.println(captain);
        System.out.println(attendant);

        System.out.println("\nPolymorphic call to getRoleDescription():");
        StaffMember[] crew = {captain, attendant};
        for (StaffMember s : crew) {
            System.out.println("  " + s.getName() + " → " + s.getRoleDescription());
        }
    }

    // =========================================================
    //  2. DISJOINT INHERITANCE
    //     A Pilot cannot be a FlightAttendant at the same time.
    // =========================================================
    static void demoDisjointInheritance() {
        System.out.println("\n========== 2. DISJOINT INHERITANCE ==========");
        System.out.println("Disjoint = an object belongs to exactly ONE concrete subtype.\n");

        Pilot p = new Pilot("Jan Nowak", "EMP-003", 14000.0, "LIC-PL-002", "CPL", 80);

        Object pAsObject = p;
        System.out.println("Is Pilot:           " + (pAsObject instanceof Pilot));
        System.out.println("Is FlightAttendant: " + (pAsObject instanceof FlightAttendant));
        System.out.println("Is StaffMember:     " + (pAsObject instanceof StaffMember));
        System.out.println("→ A Pilot can only ever be a Pilot, never simultaneously a FlightAttendant.");
    }

    // =========================================================
    //  3. OVERLAPPING INHERITANCE
    //     Aircraft can be Passenger AND/OR Cargo AND/OR Training simultaneously.
    // =========================================================
    static void demoOverlappingInheritance() {
        System.out.println("\n========== 3. OVERLAPPING INHERITANCE ==========");
        System.out.println("Overlapping = one object can hold multiple roles at once.\n");

        Aircraft combiPlane = new Aircraft("SP-LRC", "Boeing 737 Combi", 2018);

        combiPlane.enablePassengerRole(120, "Economy");
        combiPlane.enableCargoRole(5.0);

        System.out.println(combiPlane);
        System.out.println("Is passenger aircraft: " + combiPlane.isPassengerAircraft());
        System.out.println("Is cargo aircraft:     " + combiPlane.isCargoAircraft());
        System.out.println("Is training aircraft:  " + combiPlane.isTrainingAircraft());

        combiPlane.getCargoRole().loadCargo(3.2);
        System.out.println("After loading 3.2t: " + combiPlane.getCargoRole());
    }

    // =========================================================
    //  4. DYNAMIC INHERITANCE
    //     A flight changes its concrete class at each lifecycle stage.
    //     ScheduledFlight → DepartedFlight → CompletedFlight
    // =========================================================
    static void demoDynamicInheritance() {
        System.out.println("\n========== 4. DYNAMIC INHERITANCE ==========");
        System.out.println("Dynamic = an object changes its concrete class during runtime.");
        System.out.println("Each state is a separate class; transition = new instance of next class.\n");

        LocalDateTime scheduled = LocalDateTime.of(2026, 5, 1, 8, 0);

        // State 1: flight is booked and scheduled
        ScheduledFlight flight = new ScheduledFlight("LO123", "WAW→LHR", scheduled, 180);
        System.out.println("State 1 — " + flight);
        System.out.println("  Class: " + flight.getClass().getSimpleName());

        // State 2: aircraft departs (15 min late)
        LocalDateTime actualDep = LocalDateTime.of(2026, 5, 1, 8, 15);
        DepartedFlight departed = new DepartedFlight(flight, actualDep);
        System.out.println("\nState 2 — " + departed);
        System.out.println("  Class: " + departed.getClass().getSimpleName());
        System.out.println("  Delay: " + departed.getDelayMinutes() + " min");

        // State 3: aircraft lands
        LocalDateTime actualArr = LocalDateTime.of(2026, 5, 1, 10, 40);
        CompletedFlight completed = new CompletedFlight(departed, actualArr);
        System.out.println("\nState 3 — " + completed);
        System.out.println("  Class: " + completed.getClass().getSimpleName());
        System.out.println("  Duration: " + completed.getFlightDurationMinutes() + " min");
    }

    // =========================================================
    //  5. MULTI-INHERITANCE
    //     GroundCrewMember extends StaffMember implements IMechanic
    // =========================================================
    static void demoMultiInheritance() {
        System.out.println("\n========== 5. MULTI-INHERITANCE ==========");
        System.out.println("Analytical: GroundCrewMember extends StaffMember, Mechanic");
        System.out.println("Design:     extends StaffMember implements IMechanic\n");

        GroundCrewMember gc = new GroundCrewMember(
                "Tomasz Zając", "EMP-010", 5500.0, "LIC-GC-001", "EASA Part-66 B1");

        System.out.println(gc);

        System.out.println("\n-- Mechanic interface --");
        IMechanic mechanic = gc;
        mechanic.performRepair("SP-LRA", "Replaced brake pads");
        mechanic.performRepair("SP-LRB", "Hydraulic fluid top-up");
        System.out.println("Repairs done: " + mechanic.getRepairsCompleted());

        System.out.println("\n-- Type checks --");
        System.out.println("instanceof StaffMember: " + (gc instanceof StaffMember));
        System.out.println("instanceof IMechanic:   " + (gc instanceof IMechanic));
    }

    // =========================================================
    //  6. MULTI-ASPECT INHERITANCE
    //     Passenger has two independent classification axes.
    // =========================================================
    static void demoMultiAspectInheritance() {
        System.out.println("\n========== 6. MULTI-ASPECT INHERITANCE ==========");
        System.out.println("Passenger is classified along two independent axes:");
        System.out.println("  Axis 1 (loyalty): Standard | Silver | Gold");
        System.out.println("  Axis 2 (needs):   Regular | UnaccompaniedMinor | Disability\n");

        Passenger p1 = new Passenger("Zofia Malinowska", "PP-111222");
        System.out.println(p1);
        System.out.println("  Lounge access: " + p1.getLoyaltyStatus().hasLoungeAccess());
        System.out.println("  Needs assist:  " + p1.needsAssistance());

        Passenger p2 = new Passenger("Piotrek Adamski", "PP-333444");
        p2.upgradeTo(new Passenger.GoldStatus(85000));
        p2.setNeedsProfile(new Passenger.UnaccompaniedMinorNeeds(
                10, "Krzysztof Adamski", "+48 601 234 567"));
        System.out.println("\n" + p2);
        System.out.println("  Lounge access: " + p2.getLoyaltyStatus().hasLoungeAccess());
        System.out.println("  Handling note: " + p2.getNeedsProfile().getHandlingNotes());

        Passenger p3 = new Passenger("Helena Wróbel", "PP-555666");
        p3.upgradeTo(new Passenger.SilverStatus(22000));
        p3.setNeedsProfile(new Passenger.DisabilityNeeds("Wheelchair", true));
        System.out.println("\n" + p3);
        System.out.println("  Bonus miles: " + p3.getLoyaltyStatus().getBonusMilesPercent() + "%");
        System.out.println("  Handling note: " + p3.getNeedsProfile().getHandlingNotes());
    }
}
