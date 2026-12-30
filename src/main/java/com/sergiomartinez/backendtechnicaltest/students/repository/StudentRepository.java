package com.sergiomartinez.backendtechnicaltest.students.repository;

import com.sergiomartinez.backendtechnicaltest.students.dto.SearchRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;


public interface StudentRepository extends JpaRepository<StudentEntity, UUID> {

    @Query("""
           SELECT u FROM StudentEntity u
           WHERE (LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(u.surnames) LIKE LOWER(CONCAT('%', :search, '%')))
           """)
    List<StudentEntity> search(@Param("search") String search);

    boolean existsByEmail(String email);

    List<StudentEntity> findByStartDate(LocalDate localDate);

    @Query(value = """
         SELECT s.*
        FROM students s
        JOIN courses c ON c.course_id = s.course_id
        LEFT JOIN payments p ON p.student_id = s.student_id
        GROUP BY s.student_id, c.price
        HAVING CASE
                   WHEN COALESCE(SUM(p.amount), 0) = 0 THEN 'WITHOUT_PAYING'
                   WHEN COALESCE(SUM(p.amount), 0) >= c.price THEN 'PAID'
                   ELSE 'PARTIALLY_PAID'
               END = :status;
       """, nativeQuery = true)
    List<StudentEntity> findByPaymentStatus(@Param("status") String status);
}
