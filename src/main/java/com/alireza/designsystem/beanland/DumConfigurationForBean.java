package com.alireza.designsystem.beanland;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DumConfigurationForBean {

    @Bean(name = "dutchBean")
    public Message createMessage() {
        return new ADumBeanToUse();
    }
}
