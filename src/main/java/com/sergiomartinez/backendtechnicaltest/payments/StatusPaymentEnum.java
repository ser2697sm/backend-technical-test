package com.sergiomartinez.backendtechnicaltest.payments;

import java.math.BigDecimal;

public enum StatusPaymentEnum {
    PAID,
    PARTIALLY_PAID,
    WITHOUT_PAYING;

    public static StatusPaymentEnum calculate(BigDecimal price,BigDecimal totalPaid) {
        if (totalPaid.compareTo(BigDecimal.ZERO) == 0) {
            return StatusPaymentEnum.WITHOUT_PAYING;
        }
        if (totalPaid.compareTo(price)>= 0) {
            return StatusPaymentEnum.PAID;
        }
        return StatusPaymentEnum.PARTIALLY_PAID;
    }
}

