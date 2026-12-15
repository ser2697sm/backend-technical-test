package com.sergiomartinez.backendtechnicaltest.students.controllers;

import com.sergiomartinez.backendtechnicaltest.payments.dto.PaymentRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.SearchRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.service.StudentServiceImpl;
import com.sergiomartinez.backendtechnicaltest.students.dto.CreateStudentRequestDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/student")
public class StudentController {


    private final StudentServiceImpl studentService;

    public StudentController(StudentServiceImpl userService) {
        this.studentService = userService;
    }

    @PostMapping()
    public ResponseEntity<?> createStudent(@RequestBody @Valid CreateStudentRequestDTO createUserRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(createUserRequestDTO));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> editStudent(@PathVariable UUID id,
                                         @RequestBody @Valid CreateStudentRequestDTO createUserRequestDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.editStudent(id,createUserRequestDTO));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable UUID id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/pago/{id}")
    public ResponseEntity<?> payStudent(@PathVariable UUID id,
                                         @RequestBody @Valid PaymentRequestDTO paymentRequestDTO) throws Exception {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.makeAPayment(id,paymentRequestDTO));
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getStudent(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.detailUser(id));
    }

    @GetMapping()
    public ResponseEntity<?> searchStudent(SearchRequestDTO searchRequestDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.searchStudent(searchRequestDTO));
    }
}
