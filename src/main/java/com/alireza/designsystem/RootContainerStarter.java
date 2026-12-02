package com.alireza.designsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class RootContainerStarter {
    ApplicationContext context;
    public void startContainer() {
        this.context =
                SpringApplication.run(RootContainerStarter.class);
    }
}
