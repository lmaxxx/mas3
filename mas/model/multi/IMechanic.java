package mas.model.multi;

public interface IMechanic {
    boolean canRepair(String aircraftType);
    int getRepairsCount();
}
