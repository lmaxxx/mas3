package mas.model.multi;

/**
 * IMechanic — replaces the concrete Mechanic parent class for multi-inheritance.
 *
 * In the ANALYTICAL diagram, Mechanic is a full class.
 * In the DESIGN diagram, it becomes this interface because Java
 * does not allow inheriting from multiple concrete classes.
 */
public interface IMechanic {

    String getMechanicCertification();

    void performRepair(String aircraftCode, String description);

    int getRepairsCompleted();
}
