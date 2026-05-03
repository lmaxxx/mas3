package mas.model.dynamic;

import java.time.LocalDateTime;

public class ScheduledFlight {

    public String flightNumber;
    public LocalDateTime scheduledDeparture;
    public String route;

    public ScheduledFlight(LocalDateTime scheduledDeparture, String route) {
        this.scheduledDeparture = scheduledDeparture;
        this.route = route;
    }

    @Override
    public String toString() {
        return "Flight " + flightNumber + " scheduled on " + scheduledDeparture + ", route: " + route;
    }
}
