package com.alireza.designsystem.payment;

public final record PayPalPayment(
        String cardLast4,
        int amount
) implements Payment {
}
