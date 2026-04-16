package com.fooddelivery;
import java.util.*;

public class OrderService {
    private Map<String, Order> orders = new HashMap<>();

    public Order placeOrder(String customerName, List<String> items) {
        if(customerName == null || customerName.isEmpty()) {
            throw new IllegalArgumentException("Customer name required");
        }
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, customerName, items);
        orders.put(id, order);
        return order;
    }

    public Order trackOrder(String orderId) {
        return orders.get(orderId);
    }
}
