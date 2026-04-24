package com.re.session14_bai5;

import com.re.session14_bai5.controller.AppController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Session14Bai1Application {

    public static void main(String[] args) {
        AppController app = new AppController();
        app.run();
    }

}
