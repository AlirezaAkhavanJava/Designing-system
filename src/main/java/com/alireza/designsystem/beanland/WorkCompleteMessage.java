package com.alireza.designsystem.beanland;

import org.springframework.stereotype.Component;

@Component("completed")
public class WorkCompleteMessage implements Message {
    @Override
    public void send() {
        System.out.println("==== THE CONSTRUCTION FINISHED ====");
    }
}
