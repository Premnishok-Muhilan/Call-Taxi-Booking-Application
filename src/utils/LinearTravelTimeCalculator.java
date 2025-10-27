package utils;

public class LinearTravelTimeCalculator implements TravelTimeCalculator{
    public int calculateTravelTime(char pickupLocation,char dropLocation){
        return Math.abs(dropLocation-pickupLocation);
    }
}
