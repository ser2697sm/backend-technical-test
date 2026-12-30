package com.sergiomartinez.backendtechnicaltest.payments.dto;

import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record PaymentRequestDTO(
        @NotNull(message = "The amount is required.")
        @Positive(message = "The amount cannot be a negative number.")
        BigDecimal amount,
        @NotNull(message = "The payment date is required.")
        LocalDate paymentDate,
        @NotBlank(message = "The concept is required.")
        @Size(max = 255, message = "The concept cannot exceed 255 characters.")
        String concept
) {
}
