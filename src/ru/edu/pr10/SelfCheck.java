package ru.edu.pr10;

public class SelfCheck {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean cond) {
        if (cond) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        System.out.println("=== Unit-проверки ПР №10 ===");

        // Проверка 1: Фабрика создает нужный тип
        DeliveryStrategy pickup = DeliveryFactory.create(DeliveryType.PICKUP);
        check("Фабрика: PICKUP", pickup instanceof PickupDelivery);

        DeliveryStrategy courier = DeliveryFactory.create(DeliveryType.COURIER);
        check("Фабрика: COURIER", courier instanceof CourierDelivery);

        DeliveryStrategy express = DeliveryFactory.create(DeliveryType.EXPRESS);
        check("Фабрика: EXPRESS", express instanceof ExpressDelivery);

        // Проверка 2: Полиморфизм (стоимость)
        check("Стоимость: PICKUP = 0", pickup.calculateCost(10000) == 0);
        check("Стоимость: COURIER = 300", courier.calculateCost(10000) == 300);
        check("Стоимость: EXPRESS = 10% (1000)", express.calculateCost(10000) == 1000);

        // Проверка 3: Ограничения (Валидация)
        check("Валидация: PICKUP (всегда true)", pickup.isValid(100));
        check("Валидация: COURIER (всегда true)", courier.isValid(100));
        check("Валидация: EXPRESS (от 5000 -> false)", !express.isValid(4999));
        check("Валидация: EXPRESS (от 5000 -> true)", express.isValid(5000));

        System.out.println("\nИТОГО: passed=" + passed + ", failed=" + failed);
        if (failed > 0) System.exit(1);
    }
}