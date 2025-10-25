package com.example.puppalatedogfood.Admin;

public class Item {
    private String itemName;
    private String itemPrice;
    private String quantity;

    public Item(String itemName, String itemPrice, String quantity) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        this.quantity = quantity;
    }

    public String getItemName() {
        return itemName;
    }

    public String getItemPrice() {
        return itemPrice;
    }

    public String getQuantity() {
        return quantity;
    }
}
