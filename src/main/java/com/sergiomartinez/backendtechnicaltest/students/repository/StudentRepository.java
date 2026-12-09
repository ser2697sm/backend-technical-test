package com.sergiomartinez.backendtechnicaltest.students.repository;

import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;


public interface StudentRepository extends JpaRepository<StudentEntity, UUID> {

//        @Query("""
//       SELECT u FROM UsersEntity u
//       WHERE (LOWER(u.name) LIKE LOWER(CONCAT('%', :search, '%'))
//           OR LOWER(u.surnames) LIKE LOWER(CONCAT('%', :search, '%')))
//         AND u.active = :active
//       """)
//      List<StudentEntity> search(@Param("search")String search, @Param("active")boolean active);

    boolean existsByEmail(String email);
}
