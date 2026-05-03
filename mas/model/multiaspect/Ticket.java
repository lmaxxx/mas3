package mas.model.multiaspect;

public abstract class Ticket {

    public String flightNumber;
    public String passengerName;
    public String seatClass;

    private double _price = 0;
    private int _numberOfMiles = 0;

    public double getPrice() {
        if (_numberOfMiles != 0) throw new IllegalStateException("Ticket is free");
        return _price;
    }

    public void setPrice(double price) {
        if (_numberOfMiles != 0) throw new IllegalStateException("Ticket is free");
        _price = price;
    }

    public int getNumberOfMiles() {
        if (_price != 0) throw new IllegalStateException("Ticket is paid");
        return _numberOfMiles;
    }

    public void setNumberOfMiles(int miles) {
        if (_price != 0) throw new IllegalStateException("Ticket is paid");
        _numberOfMiles = miles;
    }

    public Ticket(String flightNumber, String passengerName, String seatClass) {
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.seatClass = seatClass;
    }
}
