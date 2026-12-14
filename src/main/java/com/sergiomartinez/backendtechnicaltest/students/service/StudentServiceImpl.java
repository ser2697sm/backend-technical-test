package com.sergiomartinez.backendtechnicaltest.students.service;

import com.sergiomartinez.backendtechnicaltest.common.exception.BadRequestException;
import com.sergiomartinez.backendtechnicaltest.common.exception.ResourceNotFoundException;
import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import com.sergiomartinez.backendtechnicaltest.courses.repository.CourseRepository;
import com.sergiomartinez.backendtechnicaltest.payments.StatusPaymentEnum;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentBasicResponseDTO;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentRequestDTO;
import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.payments.entity.PaymentsEntity;
import com.sergiomartinez.backendtechnicaltest.payments.repository.PaymentsRepository;
import com.sergiomartinez.backendtechnicaltest.students.dto.CreateStudentRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.SearchRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.StudentPaymentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.StudentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import com.sergiomartinez.backendtechnicaltest.students.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Slf4j
@Service
@Transactional(readOnly = true)
public class StudentServiceImpl {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final PaymentsRepository paymentsRepository;


    public StudentServiceImpl(StudentRepository userRepository, CourseRepository courseRepository, PaymentsRepository paymentsRepository) {
        this.studentRepository = userRepository;
        this.courseRepository = courseRepository;
        this.paymentsRepository = paymentsRepository;
    }
    @Transactional
    public StudentResponseDTO createStudent(CreateStudentRequestDTO createStudentRequestDTO) {

        CoursesEntity course = courseRepository.findByName(createStudentRequestDTO.course().name()).orElseThrow(
                () -> new ResourceNotFoundException("Course not found: " + createStudentRequestDTO.course())
        );

        StudentEntity student = buildStudent(createStudentRequestDTO,course);

        studentRepository.save(student);

        return toStudentDto(student);
    }
    @Transactional
    public StudentResponseDTO editStudent(UUID id,CreateStudentRequestDTO createStudentRequestDTO) {

        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student not found: " + id));

        CoursesEntity course = courseRepository.findByName(createStudentRequestDTO.course().name()).orElseThrow(
                () -> new ResourceNotFoundException("Course not found: " + createStudentRequestDTO.course())
        );

        if (!studentDb.getEmail().equals(createStudentRequestDTO.email())
                && studentRepository.existsByEmail(createStudentRequestDTO.email())) {
            throw new ResourceNotFoundException("Email already in use: " + createStudentRequestDTO.email());
        }

        studentRepository.save(editStudentEntity(createStudentRequestDTO, studentDb, course));

        return toStudentDto(studentDb);
    }
    @Transactional
    public String deleteStudent(UUID id) {
        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student not found: " + id));
        studentRepository.deleteById(studentDb.getId());

        return "Student with ID removed: " + id;
    }

    @Transactional
    public PaymentResponseDTO makeAPayment(UUID id, PaymentRequestDTO paymentDto) throws Exception {

        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student not found: " + id));
        List<PaymentsEntity> listPaymentdB = paymentsRepository.findByStudentId(studentDb.getId());

        BigDecimal amount = BigDecimal.ZERO;

        for( PaymentsEntity paymentdB:listPaymentdB) {
            amount = paymentdB.getAmount().add(amount);
        }

        PaymentsEntity payment = buildPayment(studentDb,paymentDto);
        amount = paymentDto.amount().add(amount);
        BigDecimal price = studentDb.getCourse().getPrice();

        if(amount.compareTo(price) > 0) {
            throw new BadRequestException("You cannot pay beyond the assigned course; there is no extra charge. : " + amount.subtract(price) + "€");
        }else if(price.equals(amount)) {
            payment.setStatusPayment(StatusPaymentEnum.PAID);
            studentDb.setNotes("Paid");
        } else if (price.compareTo(amount) > 0) {
            payment.setStatusPayment(StatusPaymentEnum.PARTIALLY_PAID);
            studentDb.setNotes("Remaining to be paid: " + price.subtract(amount));
            //log.info("Te queda por pagar: {}",price.subtract(amount));
        }else if(amount.equals(BigDecimal.ZERO)) {
            payment.setStatusPayment(StatusPaymentEnum.WITHOUT_PAYING);
            studentDb.setNotes("Awaiting payment");
        }

        paymentsRepository.save(payment);
        studentRepository.save(studentDb);

        return toPaymentDto(studentDb.getName(),studentDb.getCourse().getName(),payment);
    }


    public StudentPaymentResponseDTO detailUser(UUID id) {
        StudentEntity studentDb = studentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Student not found: " + id));

        List<PaymentBasicResponseDTO> listPayment = studentDb.getPayments().stream()
                      .map(this::toPaymentBasicDto)
                        .toList();

        return toStudentPaymentDto(studentDb,listPayment);
    }

    public List<StudentResponseDTO> searchStudent(SearchRequestDTO searchRequestDTO) {
        List<StudentEntity> students = new ArrayList<>();
        if(searchRequestDTO.active()) {
            if(searchRequestDTO.name() != null && !searchRequestDTO.name().isBlank()) {
                String decoded = URLDecoder.decode(searchRequestDTO.name(), StandardCharsets.UTF_8);
                students = studentRepository.search(decoded);
            }else if(searchRequestDTO.surname() != null && !searchRequestDTO.surname().isBlank()) {
                String decoded = URLDecoder.decode(searchRequestDTO.surname(), StandardCharsets.UTF_8);
                students = studentRepository.search(decoded);
            }else if(searchRequestDTO.statusPaymentEnum() != null){
                students = paymentsRepository.findByStatusPayment(searchRequestDTO.statusPaymentEnum())
                        .stream()
                        .map(PaymentsEntity::getStudent)
                        .distinct()
                        .toList();
            }else if(searchRequestDTO.date() != null) {
                students = studentRepository.findByStartDate(searchRequestDTO.date());
            }
        }

        return students.stream()
                .map(this::toStudentDto)
                .toList();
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

    private StudentResponseDTO toStudentDto(StudentEntity student) {

        List<PaymentBasicResponseDTO> listPayment = new ArrayList<>();
            student.getPayments().forEach(payments -> {
                listPayment.add(new PaymentBasicResponseDTO(
                        payments.getId(),
                        payments.getAmount(),
                        payments.getStatusPayment(),
                        payments.getPaymentDate(),
                        payments.getConcept()
                ));
            });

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
                student.getCourse().getName(),
                listPayment,
                student.getNotes(),
                student.isActive(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }

    private StudentPaymentResponseDTO toStudentPaymentDto(StudentEntity student, List<PaymentBasicResponseDTO> listPayment) {
        return new StudentPaymentResponseDTO(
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
                listPayment,
                student.getNotes(),
                student.isActive(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );
    }

    private PaymentBasicResponseDTO toPaymentBasicDto(PaymentsEntity payment) {
        return new PaymentBasicResponseDTO(
                payment.getId(),
                payment.getAmount(),
                payment.getStatusPayment(),
                payment.getPaymentDate(),
                payment.getConcept()
        );
    }

    private PaymentResponseDTO toPaymentDto(String name, CourseNameEnum courseNameEnum, PaymentsEntity payment) {
        return new PaymentResponseDTO(
                payment.getId(),
                name,
                courseNameEnum,
                payment.getAmount(),
                payment.getStatusPayment(),
                payment.getPaymentDate(),
                payment.getConcept()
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

    private PaymentsEntity buildPayment(StudentEntity studentDb, PaymentRequestDTO paymentDto) {
        return PaymentsEntity.builder()
                .student(studentDb)
                .amount(paymentDto.amount())
                .paymentDate(paymentDto.paymentDate())
                .concept(paymentDto.concept())
                .build();
    }
}
