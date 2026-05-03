package mas.model.dynamic;

import java.time.LocalDateTime;

public class DepartedFlight extends ScheduledFlight {

    public Crew assignedCrew;

    public DepartedFlight(ScheduledFlight prev, Crew assignedCrew) {
        super(prev.scheduledDeparture, prev.route);
        this.flightNumber = prev.flightNumber;
        this.assignedCrew = assignedCrew;
    }

    public static class Crew {
        public String pilotName;
        public String position;
    }
}
