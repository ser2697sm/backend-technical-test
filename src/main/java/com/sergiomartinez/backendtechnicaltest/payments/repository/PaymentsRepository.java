package com.sergiomartinez.backendtechnicaltest.payments.repository;

import com.sergiomartinez.backendtechnicaltest.payments.entity.PaymentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentsRepository extends JpaRepository<PaymentsEntity, UUID> {
}
