package mas.main;

import mas.model.abstractt.FlightAttendant;
import mas.model.abstractt.Pilot;
import mas.model.abstractt.StaffMember;
import mas.model.dynamic.CompletedFlight;
import mas.model.dynamic.DepartedFlight;
import mas.model.dynamic.ScheduledFlight;
import mas.model.multi.ChiefEngineer;
import mas.model.multi.GroundEngineer;
import mas.model.multi.IMechanic;
import mas.model.multiaspect.BusinessTicket;
import mas.model.multiaspect.EconomyTicket;
import mas.model.overlapping.CrewMember;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // 1. Abstract inheritance
        var staff = new StaffMember[]{
            new Pilot("Anna", "P-001", 8000, "ATPL-001", 60, 50),
            new FlightAttendant("Marek", "FA-002", 4000, "FA-001", 80, 30)
        };
        for (var s : staff) {
            System.out.println(s.calculateMonthlyCost());
        }

        // 2. Overlapping roles
        var captain = CrewMember.createCaptain("Jan", "Nowak", LocalDate.of(1985, 3, 10), 12000);
        System.out.println(captain.getSalary());
        try {
            System.out.println(captain.getFlightHours());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. Dynamic classification
        var scheduled = new ScheduledFlight(LocalDateTime.of(2026, 5, 3, 10, 0), "WAW→LHR");
        scheduled.flightNumber = "LO245";
        System.out.println(scheduled);

        var crew = new DepartedFlight.Crew();
        crew.pilotName = "Anna Kowalska";
        crew.position = "Captain";
        var departed = new DepartedFlight(scheduled, crew);
        System.out.println(departed.assignedCrew.pilotName);

        var completed = new CompletedFlight(scheduled, LocalDateTime.of(2026, 5, 3, 13, 0));
        System.out.println(completed.arrivalTime);

        // 4. Multi inheritance
        var engineer = new ChiefEngineer("Eva", "CE-001", 80, "Avionics");
        engineer.repair("Boeing 737");
        IMechanic asMechanic = engineer;
        System.out.println(asMechanic.getRepairsCount());

        var ground = new GroundEngineer("Tom", "GE-001", "EASA Part-66");
        System.out.println(ground.canRepair("Airbus A320"));

        // 5. Multi-aspect
        var economy = EconomyTicket.createPaidTicket("LO245", "Alice", 23, 299.99);
        System.out.println(economy.getPrice());

        var business = BusinessTicket.createFreeTicket("LO245", "Bob", true, 50000);
        System.out.println(business.getNumberOfMiles());
        try {
            System.out.println(business.getPrice());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
