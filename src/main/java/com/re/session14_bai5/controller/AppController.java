package com.re.session14_bai5.controller;

import com.re.session14_bai5.model.*;
import com.re.session14_bai5.service.PaymentService;

import java.util.*;

public class AppController {

    private Scanner sc = new Scanner(System.in);
    private PaymentService paymentService = new PaymentService();

    private Wallet wallet = new Wallet(1000);

    private List<Product> products = new ArrayList<>();

    public AppController() {
        seedData();
    }

    public void run() {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("   RIKKEI FLASH PAYMENT");
            System.out.println("==============================");
            System.out.println("1. Nạp tiền ví");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Thanh toán đơn hàng đa vendor");
            System.out.println("4. Xem số dư ví");
            System.out.println("0. Thoát");
            System.out.println("==============================");
            System.out.print("Chọn: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    depositMoney();
                    break;

                case 2:
                    showProducts();
                    break;

                case 3:
                    checkout();
                    break;

                case 4:
                    showWallet();
                    break;

                case 0:
                    System.out.println("Bye!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }


    private void depositMoney() {
        System.out.print("Nhập số tiền nạp: ");
        double money = readDouble();

        if (money <= 0) {
            System.out.println("Số tiền không hợp lệ!");
            return;
        }

        wallet.setBalance(wallet.getBalance() + money);
        System.out.println("✔ Nạp tiền thành công!");
    }

    private void showProducts() {

        System.out.println("\n===== DANH SÁCH SẢN PHẨM =====");

        for (Product p : products) {
            System.out.println(
                    "ID: " + p.getId() +
                            " | Name: " + p.getName() +
                            " | Price: " + p.getPrice() +
                            " | Stock: " + p.getStock()
            );
        }
    }

    private void checkout() {

        System.out.println("\n🛒 BẮT ĐẦU THANH TOÁN...");

        List<OrderDetail> cart = new ArrayList<>();

        cart.add(new OrderDetail(1, 1, 500, 1));
        cart.add(new OrderDetail(2, 1, 300, 2));

        try {
            paymentService.checkout(wallet,cart,products);
            System.out.println("✔ THANH TOÁN THÀNH CÔNG");
        } catch (Exception e) {
            System.out.println("✖ THANH TOÁN THẤT BẠI: " + e.getMessage());
        }
    }

    private void showWallet() {
        System.out.println("Số dư ví: " + wallet.getBalance());
    }


    private void seedData() {
        products.add(new Product("P001", "áo",3,2000,"V001"));
        products.add(new Product("P002", "quần",3,2000,"V002"));
    }

    private int readInt() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    private double readDouble() {
        try {
            return Double.parseDouble(sc.nextLine());
        } catch (Exception e) {
            return 0;
        }
    }
}
