package mas.model.multiaspect;

public class EconomyTicket extends Ticket {

    public int baggageAllowanceKg;

    private EconomyTicket(String flightNumber, String passengerName, int baggageAllowanceKg) {
        super(flightNumber, passengerName, "Economy");
        this.baggageAllowanceKg = baggageAllowanceKg;
    }

    public static EconomyTicket createPaidTicket(String flightNumber, String passengerName, int baggageAllowanceKg, double price) {
        var t = new EconomyTicket(flightNumber, passengerName, baggageAllowanceKg);
        t.setPrice(price);
        return t;
    }

    public static EconomyTicket createFreeTicket(String flightNumber, String passengerName, int baggageAllowanceKg, int numberOfMiles) {
        var t = new EconomyTicket(flightNumber, passengerName, baggageAllowanceKg);
        t.setNumberOfMiles(numberOfMiles);
        return t;
    }
}
