package com.alireza.designsystem.payment;

import java.math.BigDecimal;

public record Money(BigDecimal amount, String currency) {
}
