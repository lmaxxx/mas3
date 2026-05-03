package mas.model.multi;

public class CabinCrew extends AirlinePersonnel {

    public int maxFlightHoursPerMonth;

    public CabinCrew(String name, int maxFlightHoursPerMonth) {
        super(name);
        this.maxFlightHoursPerMonth = maxFlightHoursPerMonth;
    }
}
