package com.example.puppalatedogfood.Cart;

public class OrderItem {
    private String orderId;
    private String orderName;
    private String orderStatus;

    public OrderItem(String orderId, String orderName, String orderStatus) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.orderStatus = orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
}
