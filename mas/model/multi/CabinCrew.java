package mas.model.multi;

public class CabinCrew extends AirlinePersonnel {

    public int maxFlightHoursPerMonth;

    public CabinCrew(String name, String employeeId, int maxFlightHoursPerMonth) {
        super(name, employeeId);
        this.maxFlightHoursPerMonth = maxFlightHoursPerMonth;
    }
}
