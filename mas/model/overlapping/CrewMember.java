package mas.model.overlapping;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class CrewMember {

    public String name;
    public String surname;
    public LocalDate dateOfBirth;

    private final HashSet<CrewRole> roles = new HashSet<>();
    public Set<CrewRole> getRoles() { return roles; }

    private double _salary;
    public double getSalary() {
        if (!roles.contains(CrewRole.Captain)) throw new IllegalStateException("Crew member is not a captain");
        return _salary;
    }
    public void setSalary(double salary) {
        if (!roles.contains(CrewRole.Captain)) throw new IllegalStateException("Crew member is not a captain");
        _salary = salary;
    }

    private int _flightHours;
    public int getFlightHours() {
        if (!roles.contains(CrewRole.Attendant)) throw new IllegalStateException("Crew member is not an attendant");
        return _flightHours;
    }
    public void setFlightHours(int hours) {
        if (!roles.contains(CrewRole.Attendant)) throw new IllegalStateException("Crew member is not an attendant");
        _flightHours = hours;
    }

    private CrewMember(String name, String surname, LocalDate dateOfBirth) {
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }

    public static CrewMember createCaptain(String name, String surname, LocalDate dateOfBirth, double salary) {
        var m = new CrewMember(name, surname, dateOfBirth);
        m.roles.add(CrewRole.Captain);
        m.setSalary(salary);
        return m;
    }

    public static CrewMember createAttendant(String name, String surname, LocalDate dateOfBirth, int flightHours) {
        var m = new CrewMember(name, surname, dateOfBirth);
        m.roles.add(CrewRole.Attendant);
        m.setFlightHours(flightHours);
        return m;
    }

    public static CrewMember createCaptainAttendant(String name, String surname, LocalDate dateOfBirth, double salary, int flightHours) {
        var m = new CrewMember(name, surname, dateOfBirth);
        m.roles.add(CrewRole.Captain);
        m.roles.add(CrewRole.Attendant);
        m.setSalary(salary);
        m.setFlightHours(flightHours);
        return m;
    }
}
