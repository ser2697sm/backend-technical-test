package com.sergiomartinez.backendtechnicaltest.academyStaff.entity;

import com.sergiomartinez.backendtechnicaltest.academyStaff.AcademyStaffRoleEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "academy_staff")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademyStaffEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "academy_staff_id")
    private UUID id;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String surnames;
    @Column(nullable = false,unique = true)
    private String email;
    @Column(nullable = false)
    private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AcademyStaffRoleEnum role;
}
