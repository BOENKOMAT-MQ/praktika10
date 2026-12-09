package ru.edu.pr10;

public interface DeliveryStrategy {
    double calculateCost(double orderAmount);
    boolean isValid(double orderAmount);
    String getDescription();
}