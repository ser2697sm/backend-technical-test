package com.sergiomartinez.backendtechnicaltest.users.dto;

import com.sergiomartinez.backendtechnicaltest.courses.dto.CourseDTO;

import java.time.LocalDate;

public record CreateUserRequestDTO(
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
        CourseDTO course,
        String notes,
        boolean active
) {}
