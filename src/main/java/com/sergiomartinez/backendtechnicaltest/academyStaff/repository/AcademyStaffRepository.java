package com.sergiomartinez.backendtechnicaltest.academyStaff.repository;

import com.sergiomartinez.backendtechnicaltest.academyStaff.entity.AcademyStaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AcademyStaffRepository extends JpaRepository<AcademyStaffEntity, UUID> {
    Optional<AcademyStaffEntity> findByEmail(String email);
}
