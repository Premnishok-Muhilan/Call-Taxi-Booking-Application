package service;

import core.TaxiManager;
import model.Booking;
import model.Taxi;

import java.util.Comparator;
import java.util.List;

public class DisplayService {

    public void displayAllTaxis() {
        List<Taxi> taxis = TaxiManager.getInstance().getAllTaxis();

        if (taxis.isEmpty()) {
            System.out.println("❌ No taxis found in the system.");
            return;
        }

        System.out.println("\n=== 🚖 All Taxis Summary ===");
        for( Taxi taxi: taxis){
            System.out.println(taxi);
        }

    }

    public void displayTaxiEarnings() {
        for (Taxi taxi : TaxiManager.getInstance().getAllTaxis()) {
            System.out.println("\nTaxi-" + taxi.getTaxiID() + "   Total Earnings: Rs." + taxi.getTotalEarnings());
            System.out.println("BookingID   CustomerID   From   To   Pickup   Drop   Amount");

            for (Booking booking : taxi.getAllBookings()) {
                System.out.printf("%-11d %-12d %-6c %-5c %-8d %-6d Rs.%d%n",
                        booking.getBookingID(),
                        booking.getCustomer().getCustomerID(),
                        booking.getCustomer().getFrom(),
                        booking.getCustomer().getTo(),
                        booking.getCustomer().getPickupTime(),
                        booking.getDropTime(),
                        booking.getBookingAmount());
            }
        }
    }
}
