package com.sergiomartinez.backendtechnicaltest.payments.repository;

import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;
import com.sergiomartinez.backendtechnicaltest.payments.entity.PaymentsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface PaymentsRepository extends JpaRepository<PaymentsEntity, UUID> {

    //@Query("SELECT p FROM PaymentsEntity p WHERE p.student.id = :student_id")
    List<PaymentsEntity> findByStudentId(UUID student_id);

    List<PaymentsEntity> findByStatusPayment(StatusPaymentEnum statusPaymentEnum);

}
