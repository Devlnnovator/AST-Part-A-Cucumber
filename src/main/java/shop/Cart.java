package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Integer> items = new HashMap<>();

    private final Map<String, Double> prices = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    private String discountCode = "";

    public void add(String item, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1");
        }

        if (!prices.containsKey(item)) {
            throw new IllegalArgumentException("Invalid item");
        }

        int currentQuantity = getQuantity(item);

        if (quantity > 10 - currentQuantity) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10");
        }

        items.put(item, currentQuantity + quantity);
    }

    public void remove(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean contains(String item) {
        return items.containsKey(item);
    }

    public double getSubtotal() {
        double subtotal = 0.0;

        for (String item : items.keySet()) {
            subtotal += prices.get(item) * items.get(item);
        }

        return subtotal;
    }

    public void applyDiscount(String code) {
        if (!"SAVE10".equals(code) && !"SAVE20".equals(code)) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();

        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.90;
        }

        if ("SAVE20".equals(discountCode) && subtotal >= 100) {
            return subtotal * 0.80;
        }

        return subtotal;
    }

    public double getShipping() {
        if (items.isEmpty() || getDiscountedSubtotal() >= 50) {
            return 0.0;
        }

        return 5.0;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}