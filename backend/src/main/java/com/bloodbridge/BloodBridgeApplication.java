package com.bloodbridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BloodBridgeApplication {
    public static void main(String[] args) {
        SpringApplication.run(BloodBridgeApplication.class, args);
        System.out.println("\n🩸 BloodBridge is running at http://localhost:8080\n");
    }
}
