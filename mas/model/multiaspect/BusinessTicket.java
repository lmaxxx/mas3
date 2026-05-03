package mas.model.multiaspect;

public class BusinessTicket extends Ticket {

    public boolean loungeAccess;

    private BusinessTicket(String flightNumber, String passengerName, boolean loungeAccess) {
        super(flightNumber, passengerName, "Business");
        this.loungeAccess = loungeAccess;
    }

    public static BusinessTicket createPaidTicket(String flightNumber, String passengerName, boolean loungeAccess, double price) {
        var t = new BusinessTicket(flightNumber, passengerName, loungeAccess);
        t.setPrice(price);
        return t;
    }

    public static BusinessTicket createFreeTicket(String flightNumber, String passengerName, boolean loungeAccess, int numberOfMiles) {
        var t = new BusinessTicket(flightNumber, passengerName, loungeAccess);
        t.setNumberOfMiles(numberOfMiles);
        return t;
    }
}
