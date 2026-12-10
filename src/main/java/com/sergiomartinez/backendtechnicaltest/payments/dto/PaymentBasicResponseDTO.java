package com.sergiomartinez.backendtechnicaltest.payments.dto;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentBasicResponseDTO(
        UUID idPayment,
        BigDecimal amount,
        StatusPaymentEnum statusPayment,
        LocalDate paymentDate,
        String concept
) {
}
