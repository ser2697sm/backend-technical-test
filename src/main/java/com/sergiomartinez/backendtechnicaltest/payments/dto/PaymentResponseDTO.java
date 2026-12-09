package com.sergiomartinez.backendtechnicaltest.payments.dto;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentResponseDTO(
        UUID idPayment,
        String name,
        CourseNameEnum course,
        BigDecimal amount,
        LocalDate paymentDate,
        String concept
) {
}
