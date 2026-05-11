package com.academy.celebrate.three.model;

import com.academy.celebrate.two.shop.model.Product;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private final List<ShoppingCartItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        if (product == null || quantity <= 0) {
            return;
        }
        for (ShoppingCartItem cartItem : items) {
            if (product.getId() == cartItem.getProduct().getId()) {
                int newQuantity = cartItem.getQuantity() + quantity;
                cartItem.setQuantity(newQuantity);
                return;
            }
        }

        ShoppingCartItem newShoppingCartItem = new ShoppingCartItem(product, quantity);
        items.add(newShoppingCartItem);
    }

    public List<ShoppingCartItem> getItems() {
        return items;
    }

    public double total() {
        double total = 0;
        for (ShoppingCartItem item : items) {
            total = total + item.total();
        }
        return total;
    }
}
