package com.example.puppalatedogfood.Cart;

public class CartItem {
    private String name;
    private double price;
    private int imageResource;
    private int quantity;

    public CartItem(String name, double price, int imageResource) {
        this.name = name;
        this.price = price;
        this.imageResource = imageResource;
        this.quantity = 0;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getImageResource() {
        return imageResource;
    }

    public int getQuantity() {
        return quantity;
    }

    public void incrementQuantity() {
        quantity++;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void decrementQuantity() {
        quantity--;
    }
}
