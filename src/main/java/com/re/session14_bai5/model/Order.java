package com.re.session14_bai5.model;

public class Order {
    public Double id;
    public double total;
    public String status;

    public Order(Double id) {
        this.id = id;
        this.total = total;
        this.status = "PENDING";
    }

    public Double getId() {
        return id;
    }

    public void setId(Double id) {
        this.id = id;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}