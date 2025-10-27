package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Taxi {
    private static int taxiCounter = 0;
    private final int taxiID;
    private char currentLocation;
    private int nextFreeTime;
    private int totalEarnings;
    private final List<Booking> allBookings;

    public Taxi() {
        taxiCounter++;
        this.taxiID = taxiCounter;
        this.currentLocation = 'A';
        this.nextFreeTime = 0;
        this.totalEarnings = 0;
        this.allBookings = new ArrayList<>();
    }

    public int getTaxiID() { return taxiID; }
    public char getCurrentLocation() { return currentLocation; }
    public int getNextFreeTime() { return nextFreeTime; }
    public int getTotalEarnings() { return totalEarnings; }
    public List<Booking> getAllBookings() { return Collections.unmodifiableList(allBookings); }

    public void updateAfterBooking(char dropPoint, int dropTime, int fare, Booking booking) {
        this.currentLocation = dropPoint;
        this.nextFreeTime = dropTime;
        this.totalEarnings += fare;
        this.allBookings.add(booking);
    }

    @Override
    public String toString() {
        return "Taxi{" +
                "taxiID=" + taxiID +
                ", currentLocation=" + currentLocation +
                ", nextFreeTime=" + nextFreeTime +
                ", totalEarnings=" + totalEarnings +
                ", allBookings=" + allBookings +
                '}';
    }
}
