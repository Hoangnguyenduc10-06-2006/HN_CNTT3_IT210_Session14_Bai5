package com.re.session14_bai5.model;

public class OrderDetail {
    public int productId;
    public int qty;
    public double price;
    public int vendorId;

    public OrderDetail(int productId, int qty, double price, int vendorId) {
        this.productId = productId;
        this.qty = qty;
        this.price = price;
        this.vendorId = vendorId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getVendorId() {
        return vendorId;
    }

    public void setVendorId(int vendorId) {
        this.vendorId = vendorId;
    }
}

