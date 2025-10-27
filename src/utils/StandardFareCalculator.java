package utils;

public class StandardFareCalculator implements FareCalculator{
    /*
        Charges:
        Minimum Rs.100 for the first 5 km
        Rs.10 per km thereafter
     */
    public int calculateFare(int totalDistance){
        int baseFare = 100;
        int ratePerKm = 10;

        return baseFare + (totalDistance-5)*(ratePerKm);

    }
}
