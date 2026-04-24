package com.re.session14_bai5.service;

import com.re.session14_bai5.model.Order;
import com.re.session14_bai5.model.OrderDetail;
import com.re.session14_bai5.model.Product;
import com.re.session14_bai5.model.Wallet;

import java.util.List;

public class PaymentService {

    WalletService walletService = new WalletService();
    ProductService productService = new ProductService();

    public void checkout(Wallet wallet, List<OrderDetail> items, List<Product> products) {

        System.out.println("BEGIN TRANSACTION");

        Order order = null;

        try {
            double total = 0;


            for (OrderDetail d : items) {
                total += d.price * d.getQty();
            }

            walletService.deduct(wallet, total);

            order = new Order(total);

            for (OrderDetail d : items) {

                Product p = productService.find(products, d.productId);

                productService.checkStock(p, d.getQty());

                productService.reduceStock(p, d.getQty());

                System.out.println("Processed product " + p.getName());
            }

            order.status = "SUCCESS";

            System.out.println("COMMIT SUCCESS");
            System.out.println("PAYMENT SUCCESS");

        } catch (Exception e) {

            if (order != null)
                order.status = "FAILED";

            System.out.println("ROLLBACK: " + e.getMessage());
        }
    }
}
