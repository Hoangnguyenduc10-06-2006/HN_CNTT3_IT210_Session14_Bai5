package com.re.session14_bai5.service;

import com.re.session14_bai5.model.Wallet;

public class WalletService {

    public void deduct(Wallet w, double amount) {

        if (w.getBalance() < amount)
            throw new RuntimeException("Not enough money");

        double newBalance = w.getBalance() - amount;
        w.setBalance(newBalance);
    }
}
