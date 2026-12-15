package com.sergiomartinez.backendtechnicaltest.students.dto;

import com.sergiomartinez.backendtechnicaltest.courses.dto.CourseDTO;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

public record CreateStudentRequestDTO(
        @NotBlank(message = "The full name is required.")
        @Size(max = 120, message = "The name cannot exceed 120 characters.")
        String name,
        @NotBlank(message = "The full surname is required.")
        @Size(max = 120, message = "The surname cannot exceed 120 characters.")
        String surnames,
        @NotBlank(message = "The email is required.")
        @Email(message = "The email format is invalid.")
        @Size(max = 255, message = "The email cannot exceed 255 characters.")
        String email,
        @NotBlank(message = "The phone number is required.")
        @Size(max = 12, message = "The phone number cannot exceed 12 characters.")
        String phone_number,
        @NotNull(message = "The birth date is required.")
        LocalDate birthdate,
        @NotNull(message = "The start date is required.")
        LocalDate start_date,
        @NotBlank(message = "The address street is required.")
        @Size(max = 255, message = "The address street cannot exceed 255 characters.")
        String address_street,
        @NotBlank(message = "The address city is required.")
        @Size(max = 100, message = "The address city cannot exceed 100 characters.")
        String address_city,
        @NotBlank(message = "The address postal code is required.")
        @Size(max = 10, message = "The address postal cannot exceed 10 characters.")
        String address_postal_code,
        @NotBlank(message = "The emergency contact name is required.")
        String emergency_contact_name,
        @NotBlank(message = "The emergency contact phone is required.")
        String emergency_contact_phone,
        @NotNull(message = "The course is required.")
        @Valid
        CourseDTO course,
        @Size(max = 50, message = "The notes cannot exceed 50 characters.")
        String notes,
        @NotNull(message = "The active is required.")
        Boolean active
) {}
