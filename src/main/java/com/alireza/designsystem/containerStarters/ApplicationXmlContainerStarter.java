package com.alireza.designsystem.containerStarters;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationXmlContainerStarter {
    public static void startXmlContainer() {
        var container =
                new ClassPathXmlApplicationContext("xmlConfig.xml");
    }
}
