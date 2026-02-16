package com.ecommerce.cart;

import java.util.*;
import com.ecommerce.products.Product;

public class ShoppingCart {

    private List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        items.add(new CartItem(product, quantity));
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getItemTotal();
        }
        return total;
    }

    public void displayCart() {
        System.out.println("=== SHOPPING CART ===");
        for (CartItem item : items) {
            System.out.println(item.getProduct().getName() +
                    " x " + item.getQuantity() +
                    " = ₹" + item.getItemTotal());
        }
        System.out.println("Total: ₹" + getTotalAmount());
    }
}
