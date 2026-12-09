package ru.edu.pr10;

public class PickupDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double orderAmount) {
        return 0.0; 
    }
    @Override
    public boolean isValid(double orderAmount) {
        return true; 
    }
    @Override
    public String getDescription() {
        return "Самовывоз: бесплатно";
    }
}