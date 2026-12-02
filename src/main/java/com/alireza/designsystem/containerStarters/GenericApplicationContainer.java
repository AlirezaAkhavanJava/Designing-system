package com.alireza.designsystem.containerStarters;

import com.alireza.designsystem.dummyBeans.HelloBean;
import org.springframework.context.support.GenericApplicationContext;

public class GenericApplicationContainer {
    public static void startContainer() {
        GenericApplicationContext context = new GenericApplicationContext();
        context.registerBean(HelloBean.class);
        context.refresh();

        HelloBean greetings = context.getBean(HelloBean.class);
        greetings.greet();


    }
}
