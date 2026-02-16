package com.ecommerce.orders;

import java.util.Date;
import com.ecommerce.cart.ShoppingCart;

public class Order {

    private static int counter = 1000;
    private String orderId;
    private Date date;
    private ShoppingCart cart;

    public Order(ShoppingCart cart) {
        this.orderId = "ORD" + counter++;
        this.date = new Date();
        this.cart = cart;
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Date: " + date);
        cart.displayCart();
        double gst = cart.getTotalAmount() * 0.18;
        System.out.println("GST: ₹" + gst);
        System.out.println("Final: ₹" + (cart.getTotalAmount() + gst));
    }
}
