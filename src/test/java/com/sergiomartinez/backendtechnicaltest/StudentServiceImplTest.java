package com.sergiomartinez.backendtechnicaltest;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import com.sergiomartinez.backendtechnicaltest.courses.entity.CoursesEntity;
import com.sergiomartinez.backendtechnicaltest.courses.repository.CourseRepository;
import com.sergiomartinez.backendtechnicaltest.payments.repository.PaymentsRepository;
import com.sergiomartinez.backendtechnicaltest.students.dto.SearchRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.StudentResponseDTO;
import com.sergiomartinez.backendtechnicaltest.students.entity.StudentEntity;
import com.sergiomartinez.backendtechnicaltest.students.repository.StudentRepository;
import com.sergiomartinez.backendtechnicaltest.students.service.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceImplTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private PaymentsRepository paymentsRepository;

    @Test
    void shouldReturnAllStudentsWhenNoFiltersAreApplied() {
        // Arrange
        CoursesEntity backend = CoursesEntity.builder()
                .name(CourseNameEnum.BACKEND)
                .price(new BigDecimal("1200.00"))
                .build();

        StudentEntity ana = StudentEntity.builder()
                .id(UUID.randomUUID())
                .name("Ana")
                .course(backend)
                .active(true)
                .build();

        StudentEntity carlos = StudentEntity.builder()
                .id(UUID.randomUUID())
                .name("Carlos")
                .course(backend)
                .active(false)
                .build();

        when(studentRepository.findAll()).thenReturn(List.of(ana, carlos));

        SearchRequestDTO noFilters = new SearchRequestDTO(null, null, null, null, null, null);

        // Act
        List<StudentResponseDTO> result = studentService.searchStudent(noFilters);

        // Assert
        assertEquals(2, result.size());
        verify(studentRepository).findAll();
    }
}
