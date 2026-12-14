package com.sergiomartinez.backendtechnicaltest.students.dto;

import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SearchRequestDTO(
        String name,
        String surname,
        StatusPaymentEnum statusPaymentEnum,
        LocalDate date,
        Integer antique,
        boolean active
) {
}
