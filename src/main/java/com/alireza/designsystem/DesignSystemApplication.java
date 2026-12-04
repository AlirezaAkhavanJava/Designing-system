package com.alireza.designsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class DesignSystemApplication {

    static void main(String[] args) {
        SpringApplication.run(DesignSystemApplication.class, args);
    }
}
