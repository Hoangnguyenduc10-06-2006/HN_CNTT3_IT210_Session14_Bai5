package com.re.session14_bai5.model;


public class Product {
    private String id;
    private String name;
    private int stock;
    private double price;
    private String vendorId;

    public Product(String id, String name, int stock, double price, String vendorId) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.vendorId = vendorId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }
    public String getVendorId() { return vendorId; }

    public void setStock(int stock) { this.stock = stock; }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }
}
