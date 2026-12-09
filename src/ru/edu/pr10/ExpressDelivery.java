package ru.edu.pr10;

public class ExpressDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double orderAmount) {
        return orderAmount * 0.1; 
    }
    @Override
    public boolean isValid(double orderAmount) {
        return orderAmount >= 5000; 
    }
    @Override
    public String getDescription() {
        return "Экспресс: 10% от суммы";
    }
}