package com.sergiomartinez.backendtechnicaltest.courses.entity;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "courses")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CoursesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CourseNameEnum name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
}
