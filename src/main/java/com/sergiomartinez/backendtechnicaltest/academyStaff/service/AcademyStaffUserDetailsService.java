package com.sergiomartinez.backendtechnicaltest.academyStaff.service;

import com.sergiomartinez.backendtechnicaltest.academyStaff.entity.AcademyStaffEntity;
import com.sergiomartinez.backendtechnicaltest.academyStaff.repository.AcademyStaffRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AcademyStaffUserDetailsService implements UserDetailsService {

    private final AcademyStaffRepository academyStaffRepository;

    public AcademyStaffUserDetailsService(AcademyStaffRepository academyStaffRepository) {
        this.academyStaffRepository = academyStaffRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AcademyStaffEntity staff = academyStaffRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        return User.withUsername(staff.getEmail())
                .password(staff.getPassword())
                .roles(staff.getRole().name())
                .build();
    }
}
