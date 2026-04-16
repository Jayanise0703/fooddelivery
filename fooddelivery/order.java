package com.fooddelivery;
import java.util.List;

public class Order {
    private String orderId;
    private String customerName;
    private List<String> foodItems;
    private String status;

    public Order(String orderId, String customerName, List<String> foodItems) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.foodItems = foodItems;
        this.status = "Placed";
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
