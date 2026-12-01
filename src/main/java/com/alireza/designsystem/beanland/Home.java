package com.alireza.designsystem.beanland;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class Home {

    @Qualifier("dutchBean")
    private final Message message;

    public void run() {
        message.send();
    }


}
