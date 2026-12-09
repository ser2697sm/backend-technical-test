package com.sergiomartinez.backendtechnicaltest.courses.repository;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CourseRepository extends JpaRepository<CoursesEntity, UUID> {
    Optional<CoursesEntity> findByName(CourseNameEnum name);
}
