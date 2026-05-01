package mas.model.dynamic;

import java.time.LocalDateTime;

/**
 * DYNAMIC INHERITANCE — final state.
 *
 * Created from a DepartedFlight when the aircraft lands.
 * Copies all fields from the previous state and adds actual arrival time.
 */
public class CompletedFlight extends ScheduledFlight {

    private LocalDateTime actualDepartureTime;
    private LocalDateTime actualArrivalTime;

    public CompletedFlight(DepartedFlight prev, LocalDateTime actualArrivalTime) {
        super(prev.getFlightNumber(), prev.getRoute(),
              prev.getScheduledDeparture(), prev.getPassengerCount());
        if (actualArrivalTime == null) {
            throw new IllegalArgumentException("Actual arrival time is required.");
        }
        this.actualDepartureTime = prev.getActualDepartureTime();
        this.actualArrivalTime = actualArrivalTime;
    }

    public LocalDateTime getActualDepartureTime() { return actualDepartureTime; }
    public LocalDateTime getActualArrivalTime()   { return actualArrivalTime; }

    public long getFlightDurationMinutes() {
        return java.time.Duration.between(actualDepartureTime, actualArrivalTime).toMinutes();
    }

    @Override
    public String toString() {
        return super.toString()
                + " | actualDep=" + actualDepartureTime
                + " | arrived=" + actualArrivalTime
                + " | duration=" + getFlightDurationMinutes() + "min";
    }
}
