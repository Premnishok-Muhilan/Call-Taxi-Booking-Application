package utils;

public class LinearDistanceCalculator implements DistanceCalculator{
    int distanceBetweenLinearPoints = 15;
    public int calculateDistance(char pickupLocation,char dropLocation){
        return Math.abs(dropLocation-pickupLocation)*distanceBetweenLinearPoints;
    }
}
