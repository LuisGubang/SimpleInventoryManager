package com.example.simpleinventorymanager;

public class ItemModel {
    private String itemId;
    private String itemName;
    private int quantity;
    private String price;
    private String imageUrl;

    public ItemModel() { }

    public ItemModel(String itemId, String itemName, int quantity, String price, String imageUrl) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
        this.imageUrl = imageUrl;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public String getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }

    public void setItemId(String itemId) { this.itemId = itemId; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(String price) { this.price = price; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
