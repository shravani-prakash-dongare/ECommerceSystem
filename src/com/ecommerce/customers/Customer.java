package com.ecommerce.customers;

import com.ecommerce.cart.ShoppingCart;

public class Customer {

    private String id;
    private String name;
    private String email;
    private String address;
    private ShoppingCart cart;

    public Customer(String id, String name, String email, String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.cart = new ShoppingCart();
    }

    public ShoppingCart getCart() {
        return cart;
    }

    public String getName() {
        return name;
    }
}
