package com.sergiomartinez.backendtechnicaltest.users.service;

import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import com.sergiomartinez.backendtechnicaltest.courses.repository.CourseRepository;
import com.sergiomartinez.backendtechnicaltest.payments.repository.PaymentsRepository;
import com.sergiomartinez.backendtechnicaltest.users.dto.CreateUserRequestDTO;
import com.sergiomartinez.backendtechnicaltest.users.dto.UserResponseDTO;
import com.sergiomartinez.backendtechnicaltest.users.entity.UsersEntity;
import com.sergiomartinez.backendtechnicaltest.users.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;


    public UserServiceImpl(UserRepository userRepository, PaymentsRepository paymentsRepository, CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    public UserResponseDTO createUser(CreateUserRequestDTO createUserRequestDTO) {

        CoursesEntity course = courseRepository.findByName(createUserRequestDTO.course().name()).orElseThrow(
                () -> new IllegalArgumentException("Course not found: " + createUserRequestDTO.course())
        );

        UsersEntity user = buildUser(createUserRequestDTO,course);

        userRepository.save(user);

        return toUserDto(user);
    }



//    public List<UserResponseDTO> listUsers() {
//        List<UsersEntity> users = userRepository.findAll();
//
//        return users.stream()
//                .map(this::toUserDto)
//                .toList();
//    }

    private UserResponseDTO toUserDto(UsersEntity user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getSurnames(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getBirthdate(),
                user.getStartDate(),
                user.getAddressStreet(),
                user.getAddressCity(),
                user.getAddressPostalCode(),
                user.getEmergencyContactName(),
                user.getEmergencyContactPhone(),
                user.getCourse(),
                user.getNotes(),
                user.isActive(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
    private UsersEntity buildUser(CreateUserRequestDTO createUserRequestDTO, CoursesEntity course) {
        return UsersEntity.builder()
                .name(createUserRequestDTO.name())
                .surnames(createUserRequestDTO.surnames())
                .email(createUserRequestDTO.email())
                .phoneNumber(createUserRequestDTO.phone_number()).
                birthdate(createUserRequestDTO.birthdate()).
                startDate(createUserRequestDTO.start_date()).
                addressStreet(createUserRequestDTO.address_street())
                .addressCity(createUserRequestDTO.address_city()).
                addressPostalCode(createUserRequestDTO.address_postal_code())
                .emergencyContactName(createUserRequestDTO.emergency_contact_name())
                .emergencyContactPhone(createUserRequestDTO.emergency_contact_phone())
                .course(course)
                .notes(createUserRequestDTO.notes())
                .active(createUserRequestDTO.active())
                .build();
    }
}
