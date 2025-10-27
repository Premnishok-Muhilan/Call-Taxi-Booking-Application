package service;


import model.Booking;
import model.Customer;
import model.Taxi;
import utils.DistanceCalculator;
import utils.FareCalculator;
import utils.TravelTimeCalculator;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookingService {

    private final DistanceCalculator distanceCalculator;
    private final FareCalculator fareCalculator;
    private final TravelTimeCalculator timeCalculator;

    public BookingService(DistanceCalculator distanceCalculator,
                          FareCalculator fareCalculator,
                          TravelTimeCalculator timeCalculator) {
        this.distanceCalculator = distanceCalculator;
        this.fareCalculator = fareCalculator;
        this.timeCalculator = timeCalculator;
    }

    public Booking bookTaxi(List<Taxi> allTaxis, Customer customer) {
        List<Taxi> freeTaxis = getAvailableTaxis(allTaxis, customer.getFrom(), customer.getPickupTime());

        if (freeTaxis.isEmpty()) {
            System.out.println("❌ No taxis available at this time!");
            return null;
        }

        Taxi selectedTaxi = selectOptimalTaxi(freeTaxis, customer.getFrom())
                .orElseThrow(() -> new IllegalStateException("No valid taxi found"));

        int distance = distanceCalculator.calculateDistance(customer.getFrom(), customer.getTo());
        int fare = fareCalculator.calculateFare(distance);
        int dropTime = customer.getPickupTime() + timeCalculator.calculateTravelTime(customer.getFrom(), customer.getTo());

        Booking booking = new Booking(dropTime, fare, customer, selectedTaxi.getTaxiID());
        selectedTaxi.updateAfterBooking(customer.getTo(), dropTime, fare, booking);

        System.out.printf("✅ Booking Confirmed! Taxi %d allocated to Customer %d%n",
                selectedTaxi.getTaxiID(), customer.getCustomerID());

        return booking;
    }

    private List<Taxi> getAvailableTaxis(List<Taxi> taxis, char pickup, int pickupTime) {
        return taxis.stream()
                .filter(taxi -> taxi.getNextFreeTime() +
                        timeCalculator.calculateTravelTime(taxi.getCurrentLocation(), pickup) <= pickupTime)
                .collect(Collectors.toList());
    }

    private Optional<Taxi> selectOptimalTaxi(List<Taxi> taxis, char pickup) {
        return taxis.stream()
                .min(Comparator
                        .comparingInt((Taxi taxi) -> distanceCalculator.calculateDistance(taxi.getCurrentLocation(), pickup))
                        .thenComparingInt(Taxi::getTotalEarnings));
    }
}

