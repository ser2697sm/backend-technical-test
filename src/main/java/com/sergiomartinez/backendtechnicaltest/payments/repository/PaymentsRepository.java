package com.sergiomartinez.backendtechnicaltest.payments.repository;

import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;
import com.sergiomartinez.backendtechnicaltest.payments.entity.PaymentsEntity;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface PaymentsRepository extends JpaRepository<PaymentsEntity, UUID> {
    List<PaymentsEntity> findByStudentId(UUID student_id);

    @Query("""
        SELECT COALESCE(SUM(p.amount),0)
        FROM PaymentsEntity p
        WHERE p.student.id = :studentId
    """)
    BigDecimal sumAmountByStudentId(@Param("studentId") UUID studentId);
}

