package com.sergiomartinez.backendtechnicaltest.students.service;

import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import com.sergiomartinez.backendtechnicaltest.courses.repository.CourseRepository;
import com.sergiomartinez.backendtechnicaltest.payments.repository.PaymentsRepository;
import com.sergiomartinez.backendtechnicaltest.students.dto.CreateStudentRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.StudentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import com.sergiomartinez.backendtechnicaltest.students.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class StudentServiceImpl {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;


    public StudentServiceImpl(StudentRepository userRepository, PaymentsRepository paymentsRepository, CourseRepository courseRepository) {
        this.studentRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    public StudentResponseDTO createStudent(CreateStudentRequestDTO createStudentRequestDTO) {

        CoursesEntity course = courseRepository.findByName(createStudentRequestDTO.course().name()).orElseThrow(
                () -> new IllegalArgumentException("Course not found: " + createStudentRequestDTO.course())
        );

        StudentEntity student = buildStudent(createStudentRequestDTO,course);

        studentRepository.save(student);

        return toStudentDto(student);
    }

    public StudentResponseDTO editStudent(UUID id,CreateStudentRequestDTO createStudentRequestDTO) {

        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Student not found: " + id));

        CoursesEntity course = courseRepository.findByName(createStudentRequestDTO.course().name()).orElseThrow(
                () -> new IllegalArgumentException("Course not found: " + createStudentRequestDTO.course())
        );

        if (!studentDb.getEmail().equals(createStudentRequestDTO.email())
                && studentRepository.existsByEmail(createStudentRequestDTO.email())) {
            throw new IllegalArgumentException("Email already in use: " + createStudentRequestDTO.email());
        }

        studentRepository.save(editStudentEntity(createStudentRequestDTO, studentDb, course));

        return toStudentDto(studentDb);
    }

    public String deleteStudent(UUID id) {
        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Student not found: " + id));
        studentRepository.deleteById(studentDb.getId());

        return "Student with ID removed: " + id;
    }

    private StudentEntity editStudentEntity(CreateStudentRequestDTO createStudentRequestDTO, StudentEntity studentDb, CoursesEntity course) {
        studentDb.setName(createStudentRequestDTO.name());
        studentDb.setSurnames(createStudentRequestDTO.surnames());
        studentDb.setEmail(createStudentRequestDTO.email());
        studentDb.setPhoneNumber(createStudentRequestDTO.phone_number());
        studentDb.setBirthdate(createStudentRequestDTO.birthdate());
        studentDb.setStartDate(createStudentRequestDTO.start_date());
        studentDb.setAddressStreet(createStudentRequestDTO.address_street());
        studentDb.setAddressCity(createStudentRequestDTO.address_city());
        studentDb.setAddressPostalCode(createStudentRequestDTO.address_postal_code());
        studentDb.setEmergencyContactName(createStudentRequestDTO.emergency_contact_name());
        studentDb.setEmergencyContactPhone(createStudentRequestDTO.emergency_contact_phone());
        studentDb.setCourse(course);
        studentDb.setNotes(createStudentRequestDTO.notes());
        studentDb.setActive(createStudentRequestDTO.active());

        return studentDb;
    }


//    public List<UserResponseDTO> listUsers() {
//        List<UsersEntity> users = userRepository.findAll();
//
//        return users.stream()
//                .map(this::toUserDto)
//                .toList();
//    }

    private StudentResponseDTO toStudentDto(StudentEntity student) {
        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getSurnames(),
                student.getEmail(),
                student.getPhoneNumber(),
                student.getBirthdate(),
                student.getStartDate(),
                student.getAddressStreet(),
                student.getAddressCity(),
                student.getAddressPostalCode(),
                student.getEmergencyContactName(),
                student.getEmergencyContactPhone(),
                student.getCourse(),
                student.getNotes(),
                student.isActive(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }
    private StudentEntity buildStudent(CreateStudentRequestDTO createStudentRequestDTO, CoursesEntity course) {
        return StudentEntity.builder()
                .name(createStudentRequestDTO.name())
                .surnames(createStudentRequestDTO.surnames())
                .email(createStudentRequestDTO.email())
                .phoneNumber(createStudentRequestDTO.phone_number()).
                birthdate(createStudentRequestDTO.birthdate()).
                startDate(createStudentRequestDTO.start_date()).
                addressStreet(createStudentRequestDTO.address_street())
                .addressCity(createStudentRequestDTO.address_city()).
                addressPostalCode(createStudentRequestDTO.address_postal_code())
                .emergencyContactName(createStudentRequestDTO.emergency_contact_name())
                .emergencyContactPhone(createStudentRequestDTO.emergency_contact_phone())
                .course(course)
                .notes(createStudentRequestDTO.notes())
                .active(createStudentRequestDTO.active())
                .build();
    }
}
