package com.alireza.designsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.Instant;

@SpringBootApplication
public class DesignSystemApplication {

    static void main(String[] args) {
        SpringApplication.run(DesignSystemApplication.class, args);

        System.out.println(Instant.now().toString());



    }

}
