package mas.model.overlapping;

import java.io.Serializable;

/**
 * OVERLAPPING INHERITANCE example via composition.
 *
 * An Aircraft can simultaneously hold multiple roles:
 *   - PassengerRole (carries passengers)
 *   - CargoRole     (carries freight)
 *   - TrainingRole  (used for pilot training)
 *
 * Any combination of roles can be active at once — a single plane can be
 * both Passenger AND Cargo, which is common in real aviation.
 * Roles are independent inner objects; null means the role is not active.
 */
public class Aircraft {

    private String registrationCode;
    private String model;
    private int manufactureYear;

    private PassengerRole passengerRole;
    private CargoRole cargoRole;
    private TrainingRole trainingRole;

    public Aircraft(String registrationCode, String model, int manufactureYear) {
        if (registrationCode == null || registrationCode.isBlank()) {
            throw new IllegalArgumentException("Registration code is required.");
        }
        this.registrationCode = registrationCode;
        this.model = model;
        this.manufactureYear = manufactureYear;
    }

    public void enablePassengerRole(int seatCapacity, String cabinClass) {
        this.passengerRole = new PassengerRole(seatCapacity, cabinClass);
    }

    public void enableCargoRole(double maxCargoTonnes) {
        this.cargoRole = new CargoRole(maxCargoTonnes);
    }

    public void enableTrainingRole(String trainingProgram) {
        this.trainingRole = new TrainingRole(trainingProgram);
    }

    public boolean isPassengerAircraft() { return passengerRole != null; }
    public boolean isCargoAircraft()     { return cargoRole != null; }
    public boolean isTrainingAircraft()  { return trainingRole != null; }

    public PassengerRole getPassengerRole() { return passengerRole; }
    public CargoRole getCargoRole()         { return cargoRole; }
    public TrainingRole getTrainingRole()   { return trainingRole; }

    public String getRegistrationCode() { return registrationCode; }
    public String getModel()            { return model; }
    public int getManufactureYear()     { return manufactureYear; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Aircraft[").append(registrationCode).append("] ").append(model)
          .append(" (").append(manufactureYear).append(") | roles: ");
        if (isPassengerAircraft()) sb.append("[PASSENGER: ").append(passengerRole).append("] ");
        if (isCargoAircraft())     sb.append("[CARGO: ").append(cargoRole).append("] ");
        if (isTrainingAircraft())  sb.append("[TRAINING: ").append(trainingRole).append("] ");
        if (!isPassengerAircraft() && !isCargoAircraft() && !isTrainingAircraft()) {
            sb.append("none (grounded)");
        }
        return sb.toString();
    }

    // =========================================================
    //  Inner classes — each models one overlapping role
    // =========================================================

    public class PassengerRole implements Serializable {
        private int seatCapacity;
        private String cabinClass;

        private PassengerRole(int seatCapacity, String cabinClass) {
            if (seatCapacity <= 0) throw new IllegalArgumentException("Seat capacity must be positive.");
            this.seatCapacity = seatCapacity;
            this.cabinClass = cabinClass;
        }

        public int getSeatCapacity()    { return seatCapacity; }
        public String getCabinClass()   { return cabinClass; }
        public Aircraft getAircraft()   { return Aircraft.this; }

        @Override
        public String toString() { return "seats=" + seatCapacity + ", class=" + cabinClass; }
    }

    public class CargoRole implements Serializable {
        private double maxCargoTonnes;
        private double currentLoadTonnes;

        private CargoRole(double maxCargoTonnes) {
            if (maxCargoTonnes <= 0) throw new IllegalArgumentException("Cargo capacity must be positive.");
            this.maxCargoTonnes = maxCargoTonnes;
            this.currentLoadTonnes = 0;
        }

        public void loadCargo(double tonnes) {
            if (currentLoadTonnes + tonnes > maxCargoTonnes) {
                throw new IllegalStateException("Load would exceed cargo capacity of " + maxCargoTonnes + "t.");
            }
            this.currentLoadTonnes += tonnes;
        }

        public void unloadAll()                   { this.currentLoadTonnes = 0; }
        public double getMaxCargoTonnes()          { return maxCargoTonnes; }
        public double getCurrentLoadTonnes()       { return currentLoadTonnes; }
        public Aircraft getAircraft()              { return Aircraft.this; }

        @Override
        public String toString() { return "cargo=" + currentLoadTonnes + "/" + maxCargoTonnes + "t"; }
    }

    public class TrainingRole implements Serializable {
        private String trainingProgram;
        private int trainingSessions;

        private TrainingRole(String trainingProgram) {
            if (trainingProgram == null || trainingProgram.isBlank()) {
                throw new IllegalArgumentException("Training program name is required.");
            }
            this.trainingProgram = trainingProgram;
            this.trainingSessions = 0;
        }

        public void recordSession()              { this.trainingSessions++; }
        public String getTrainingProgram()       { return trainingProgram; }
        public int getTrainingSessions()         { return trainingSessions; }
        public Aircraft getAircraft()            { return Aircraft.this; }

        @Override
        public String toString() { return "program=" + trainingProgram + ", sessions=" + trainingSessions; }
    }
}
