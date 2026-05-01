package mas.model.dynamic;

import java.time.LocalDateTime;

/**
 * DYNAMIC INHERITANCE — intermediate state.
 *
 * Created from a ScheduledFlight when the aircraft actually departs.
 * Copies all base fields from the previous state and adds actual departure time.
 */
public class DepartedFlight extends ScheduledFlight {

    private LocalDateTime actualDepartureTime;

    public DepartedFlight(ScheduledFlight prev, LocalDateTime actualDepartureTime) {
        super(prev.getFlightNumber(), prev.getRoute(),
              prev.getScheduledDeparture(), prev.getPassengerCount());
        if (actualDepartureTime == null) {
            throw new IllegalArgumentException("Actual departure time is required.");
        }
        this.actualDepartureTime = actualDepartureTime;
    }

    public LocalDateTime getActualDepartureTime() { return actualDepartureTime; }

    public long getDelayMinutes() {
        return java.time.Duration.between(getScheduledDeparture(), actualDepartureTime).toMinutes();
    }

    @Override
    public String toString() {
        long delay = getDelayMinutes();
        return super.toString()
                + " | actualDep=" + actualDepartureTime
                + (delay > 0 ? " | delay=" + delay + "min" : " | on time");
    }
}
