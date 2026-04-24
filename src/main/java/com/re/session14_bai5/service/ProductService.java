package com.re.session14_bai5.service;

import com.re.session14_bai5.model.Product;

import java.util.List;

public class ProductService {

    public Product find(List<Product> list, int id) {
        return list.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void checkStock(Product p, int qty) {
        if (p.getStock() < qty)
            throw new RuntimeException("Out of stock");
    }

    public void reduceStock(Product p, int qty) {
        int newStock = p.getStock() - qty;
        p.setStock(newStock);
    }
}