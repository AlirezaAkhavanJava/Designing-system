package com.alireza.designsystem.containerStarters;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

public class AnnotationContainerStarter {
    public static void startContainer() {
        var context =
                new AnnotationConfigApplicationContext();
        context.register(ConfigScanner.class);

    }


    @Configuration
    @ComponentScan("com.alireza")
    private static class ConfigScanner {
    }
}


