
package com.ecommerce.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private int orderId;
    private int customerId;
    private List<CartItem> cartItems;
    private String orderStatus;
    private LocalDateTime orderDate;

    // Constructor
    public Order(int orderId, int customerId,
                 List<CartItem> cartItems,
                 String orderStatus,
                 LocalDateTime orderDate) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.cartItems = cartItems;
        this.orderStatus = orderStatus;
        this.orderDate = orderDate;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        return "Order [orderId=" + orderId
                + ", customerId=" + customerId
                + ", cartItems=" + cartItems
                + ", orderStatus=" + orderStatus
                + ", orderDate=" + orderDate + "]";
    }
}
