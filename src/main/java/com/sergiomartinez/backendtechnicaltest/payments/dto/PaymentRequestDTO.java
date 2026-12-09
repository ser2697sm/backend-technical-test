package com.sergiomartinez.backendtechnicaltest.payments.dto;

import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentRequestDTO(
        BigDecimal amount,
        LocalDate paymentDate,
        String concept
) {
}
