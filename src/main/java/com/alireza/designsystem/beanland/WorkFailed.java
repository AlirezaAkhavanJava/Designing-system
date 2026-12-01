package com.alireza.designsystem.beanland;

import org.springframework.stereotype.Component;

@Component("failed")
public class WorkFailed implements Message {
    @Override
    public void send() {
        System.out.println("WORK FAILED");
    }
}
