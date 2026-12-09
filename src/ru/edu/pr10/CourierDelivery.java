package ru.edu.pr10;

public class CourierDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double orderAmount) {
        return 300.0; 
    }
    @Override
    public boolean isValid(double orderAmount) {
        return true;
    }
    @Override
    public String getDescription() {
        return "Курьер: 300 руб.";
    }
}