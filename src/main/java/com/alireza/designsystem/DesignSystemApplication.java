package com.alireza.designsystem;

import com.alireza.designsystem.beanland.Home;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.time.Instant;

@SpringBootApplication
public class DesignSystemApplication {

    static void main(String[] args) {
        ApplicationContext context
                = SpringApplication.run(DesignSystemApplication.class, args);

        System.out.println(Instant.now().toString());

        Home home = context.getBean(Home.class);
        home.run();


    }

}
