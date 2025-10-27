package model;

public class Booking {
    private static int bookingCounter = 0;

    private final int bookingID;
    private final int dropTime;
    private final int bookingAmount;
    private final Customer customer;
    private final int taxiID;

    public Booking(int dropTime, int amount, Customer customer, int taxiID) {
        bookingCounter++;
        this.bookingID = bookingCounter;
        this.dropTime = dropTime;
        this.bookingAmount = amount;
        this.customer = customer;
        this.taxiID = taxiID;
    }

    public int getBookingID() { return bookingID; }
    public int getDropTime() { return dropTime; }
    public int getBookingAmount() { return bookingAmount; }
    public Customer getCustomer() { return customer; }
    public int getTaxiID() { return taxiID; }

    @Override
    public String toString() {
        return String.format(
                "BookingID: %d | TaxiID: %d | CustomerID: %d | From: %c | To: %c | Pickup: %d | Drop: %d | Amount: Rs.%d ",
                bookingID, taxiID, customer.getCustomerID(),
                customer.getFrom(), customer.getTo(),
                customer.getPickupTime(), dropTime, bookingAmount
        );
    }
}
