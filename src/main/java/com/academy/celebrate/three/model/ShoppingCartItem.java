package com.academy.celebrate.three.model;

import com.academy.celebrate.two.shop.model.Product;

import java.io.Serializable;

/// **
// *   Konstruktor sa svim parametrima.
// *
// *   GETTERS...
// *
// *
// *   SETTERS
// *
// *
// * @param product
// * @param quantity
// */
public class ShoppingCartItem implements Serializable {

    private Product product;
    private int quantity;

    public ShoppingCartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double total() {
        double unitPrice = product.getPrice();
        return unitPrice * quantity;
    }
}
