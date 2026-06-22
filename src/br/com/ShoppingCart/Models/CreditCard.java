package br.com.ShoppingCart.Models;

import java.util.ArrayList;
import java.util.List;

public class CreditCard {

    private double creditLimit;
    private double balance;
    private List<Product> cart;

    public CreditCard(double creditLimit) {
        this.creditLimit = creditLimit;
        this.balance = creditLimit;
        this.cart = new ArrayList<>();
    }

    public boolean addToCart(Product product){
        if (this.balance > product.getPrice()){
            this.balance -= product.getPrice();
            this.cart.add(product);
            return true;
        }

        return false;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    public double getBalance() {
        return balance;
    }

    public List<Product> getCart() {
        return cart;
    }
}
