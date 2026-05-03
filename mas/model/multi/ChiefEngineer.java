package mas.model.multi;

public class ChiefEngineer extends CabinCrew implements IMechanic {

    public String specialization;
    private int repairsCount;

    public ChiefEngineer(String name, String employeeId, int maxFlightHoursPerMonth, String specialization) {
        super(name, employeeId, maxFlightHoursPerMonth);
        this.specialization = specialization;
    }

    @Override
    public boolean canRepair(String aircraftType) {
        return aircraftType != null && !aircraftType.isBlank();
    }

    @Override
    public int getRepairsCount() {
        return repairsCount;
    }

    public void repair(String aircraftType) {
        if (!canRepair(aircraftType)) throw new IllegalArgumentException("Invalid aircraft type");
        repairsCount++;
    }
}
