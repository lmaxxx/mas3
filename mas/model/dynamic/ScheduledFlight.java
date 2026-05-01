package mas.model.dynamic;

import java.time.LocalDateTime;

/**
 * DYNAMIC INHERITANCE — base state.
 *
 * A flight starts as ScheduledFlight. As it progresses through its lifecycle
 * it becomes a DepartedFlight, then a CompletedFlight. Each state is a
 * separate class; transitioning means constructing a new instance of the next
 * class and passing the current state to its constructor.
 *
 * This mirrors the pattern: OpenRepair → AssignedRepair → CompletedRepair.
 */
public class ScheduledFlight {

    private String flightNumber;
    private String route;
    private LocalDateTime scheduledDeparture;
    private int passengerCount;

    public ScheduledFlight(String flightNumber, String route,
                           LocalDateTime scheduledDeparture, int passengerCount) {
        if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number is required.");
        }
        if (passengerCount < 0) {
            throw new IllegalArgumentException("Passenger count cannot be negative.");
        }
        this.flightNumber = flightNumber;
        this.route = route;
        this.scheduledDeparture = scheduledDeparture;
        this.passengerCount = passengerCount;
    }

    public String getFlightNumber()            { return flightNumber; }
    public String getRoute()                   { return route; }
    public LocalDateTime getScheduledDeparture() { return scheduledDeparture; }
    public int getPassengerCount()             { return passengerCount; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + flightNumber + "] " + route
                + " | scheduled=" + scheduledDeparture
                + " | pax=" + passengerCount;
    }
}
