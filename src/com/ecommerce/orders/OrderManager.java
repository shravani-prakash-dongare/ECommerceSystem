package com.ecommerce.orders;

import java.util.*;

public class OrderManager {

    private List<Order> orders = new ArrayList<>();

    public void placeOrder(Order order) {
        orders.add(order);
    }

    public void showOrders() {
        for (Order o : orders) {
            o.displayOrder();
        }
    }
}
