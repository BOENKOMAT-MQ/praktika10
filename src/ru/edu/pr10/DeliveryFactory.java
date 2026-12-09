package ru.edu.pr10;

public class DeliveryFactory {
    public static DeliveryStrategy create(DeliveryType type) {
        switch (type) {
            case PICKUP: return new PickupDelivery();
            case COURIER: return new CourierDelivery();
            case EXPRESS: return new ExpressDelivery();
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}