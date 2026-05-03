package mas.model.dynamic;

import java.time.LocalDateTime;

public class CompletedFlight extends ScheduledFlight {

    public LocalDateTime arrivalTime;

    public CompletedFlight(ScheduledFlight prev, LocalDateTime arrivalTime) {
        super(prev.scheduledDeparture, prev.route);
        this.flightNumber = prev.flightNumber;
        this.arrivalTime = arrivalTime;
    }
}
