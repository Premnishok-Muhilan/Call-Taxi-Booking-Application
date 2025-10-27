package model;

public class Customer {
    private final int customerID;
    private final char from;
    private final char to;
    private final int pickupTime;

    public Customer(int customerID, char from, char to, int pickupTime) {
        this.customerID = customerID;
        this.from = from;
        this.to = to;
        this.pickupTime = pickupTime;
    }

    public int getCustomerID() {
        return customerID;
    }

    public char getFrom() {
        return from;
    }

    public char getTo() {
        return to;
    }

    public int getPickupTime() {
        return pickupTime;
    }

    public static boolean isValidPoint(char point) {
        return point >= 'A' && point <= 'F';
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerID=" + customerID +
                ", from=" + from +
                ", to=" + to +
                ", pickupTime=" + pickupTime +
                '}';
    }
}
