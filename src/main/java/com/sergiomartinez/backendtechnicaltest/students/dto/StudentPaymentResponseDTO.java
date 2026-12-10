package com.sergiomartinez.backendtechnicaltest.students.dto;

import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentBasicResponseDTO;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.payments.entity.PaymentsEntity;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public record StudentPaymentResponseDTO(
        UUID id,
        String name,
        String surnames,
        String email,
        String phone_number,
        LocalDate birthdate,
        LocalDate start_date,
        String address_street,
        String address_city,
        String address_postal_code,
        String emergency_contact_name,
        String emergency_contact_phone,
        List<PaymentBasicResponseDTO> payments,
        String notes,
        boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}
