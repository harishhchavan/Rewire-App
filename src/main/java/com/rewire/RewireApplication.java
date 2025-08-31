package com.rewire;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.rewire")
public class RewireApplication {
    public static void main(String[] args) {
        SpringApplication.run(RewireApplication.class, args);
    }
}
