package com.sergiomartinez.backendtechnicaltest;

import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatusPaymentEnumTest {

    @Test
    void shouldBeWithoutPayingWhenNothingIsPaid() {
        BigDecimal price = new BigDecimal("1200.00");
        BigDecimal totalPrice = BigDecimal.ZERO;

        StatusPaymentEnum result = StatusPaymentEnum.calculate(price,totalPrice);

        assertEquals(StatusPaymentEnum.WITHOUT_PAYING,result);
    }

    @Test
    void shouldBePartiallyPaidWhenSomeIsPaid() {
        BigDecimal price = new BigDecimal("1200.00");
        BigDecimal totalPrice = new BigDecimal("400.00");

        StatusPaymentEnum result = StatusPaymentEnum.calculate(price,totalPrice);

        assertEquals(StatusPaymentEnum.PARTIALLY_PAID,result);
    }

    @Test
    void shouldBePaidWhenAmountHasNoDecimals() {
        BigDecimal price = new BigDecimal("1200.00");
        BigDecimal totalPrice = new BigDecimal("1200");

        StatusPaymentEnum result = StatusPaymentEnum.calculate(price,totalPrice);

        assertEquals(StatusPaymentEnum.PAID,result);
    }
}
