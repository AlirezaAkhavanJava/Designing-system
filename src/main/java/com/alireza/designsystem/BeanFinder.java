package com.alireza.designsystem;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BeanFinder {
    private final BeanFactory beanFactory;
}
