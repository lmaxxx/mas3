package mas.model.multi;

public class GroundEngineer extends AirlinePersonnel implements IMechanic {

    public String certificationLevel;
    private int repairsCount;

    public GroundEngineer(String name, String employeeId, String certificationLevel) {
        super(name, employeeId);
        this.certificationLevel = certificationLevel;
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
