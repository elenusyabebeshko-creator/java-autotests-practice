package org.example;

public class OrderCost2 {
    public static void main(String[] args) {
        double pricePerItem = 25.50; // цена одной единицы товара
        double weightPerItem = 0.8;  // вес одной единицы в килограммах
        int quantity = 4;            // количество единиц
        boolean hasDiscount = true;  // есть ли льгота на пошлину

        double totalCost = calculateTotalCost(pricePerItem, quantity);
        double totalWeight = calculateTotalWeight(weightPerItem, quantity);
        double deliveryCost = calculateDeliveryCost(totalWeight);
        double discount = calculateDiscount(hasDiscount, totalCost);
        double costWithDiscount = calculateCostWithDiscount(totalCost, discount);
        double duty = calculateDuty(costWithDiscount, hasDiscount);
        double total = calculateTotal(costWithDiscount, deliveryCost, duty);

        printResult(totalWeight, totalCost, discount, costWithDiscount, deliveryCost, duty, total);
    }

    // метод для расчета стоимости товаров в USD
    public static double calculateTotalCost(double pricePerItem, int quantity) {
        return pricePerItem * quantity;
    }

    // метод для расчета общего веса заказа в кг
    public static double calculateTotalWeight(double weightPerItem, int quantity) {
        return weightPerItem * quantity;
    }

    // метод для расчета доставки: до 2 кг включительно - 5 USD, если внс больше - то 12 USD
    public static double calculateDeliveryCost(double totalWeight) {
        if (totalWeight <= 2) {
            return 5;
        }
        return 12;
    }

    // метод для расчета скидки: 10% применяем, если hasDiscount = true и стоимость товаров больше 50
    public static double calculateDiscount(boolean hasDiscount, double totalCost) {
        if (hasDiscount && totalCost > 50) {
            return totalCost * 0.10;
        }
        return 0;
    }

    // метод для расчета стоимости товаров с учётом скидки
    public static double calculateCostWithDiscount(double totalCost, double discount) {
        return totalCost - discount;
    }

    // метод для расчета пошлины: 10% применяется к стоимости товаров (с учётом скидки), если нет скидки и стоимость более 100 USD
    public static double calculateDuty(double costWithDiscount, boolean hasDiscount) {
        if (costWithDiscount > 100 && !hasDiscount) {
            return costWithDiscount * 0.10;
        }
        return 0;
    }

    // метод для расчета итоговой суммы к оплате
    public static double calculateTotal(double costWithDiscount, double deliveryCost, double duty) {
        return costWithDiscount + deliveryCost + duty;
    }

    // метод для вывода результатов
    public static void printResult(double totalWeight, double totalCost, double discount,
                                   double costWithDiscount, double deliveryCost,
                                   double duty, double total) {
        System.out.println("Общий вес заказа: " + String.format("%.2f", totalWeight) + " кг");
        System.out.println("Стоимость товаров: " + String.format("%.2f", totalCost) + " USD");
        if (discount == 0) {
            System.out.println("Скидка не предусмотрена");
        }
        System.out.println("Скидка: " + String.format("%.2f", discount) + " USD");
        System.out.println("Стоимость товаров с учётом скидки: " + String.format("%.2f", costWithDiscount) + " USD");
        System.out.println("Доставка: " + String.format("%.2f", deliveryCost) + " USD");
        System.out.println("Пошлина: " + String.format("%.2f", duty) + " USD");
        System.out.println("Итого к оплате: " + String.format("%.2f", total) + " USD");
    }
}
