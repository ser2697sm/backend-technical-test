package com.sergiomartinez.backendtechnicaltest;

import com.sergiomartinez.backendtechnicaltest.common.config.SecurityConfig;
import com.sergiomartinez.backendtechnicaltest.dtoTest.StudentTestData;
import com.sergiomartinez.backendtechnicaltest.students.controllers.StudentController;
import com.sergiomartinez.backendtechnicaltest.students.dto.SearchRequestDTO;
import com.sergiomartinez.backendtechnicaltest.students.service.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(StudentController.class)
@Import(SecurityConfig.class)
public class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentServiceImpl studentService;

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnForbiddenWhenAssistantRegistersPayment() throws Exception {

        UUID studentId = UUID.randomUUID();

        mockMvc.perform(post("/api/student/pay/{id}",studentId)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {
                                  "amount": 500.00,
                                  "paymentDate": "2026-12-17",
                                  "concept": "Matrícula"
                                }
                                """))
                .andExpect(status().isForbidden());

        verifyNoInteractions(studentService);
    }

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnForbiddenWhenAssistantCreateStudent() throws Exception {

        mockMvc.perform(post("/api/student/")
                        .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(StudentTestData.createStudentRequest())))
                .andExpect(status().isForbidden());

        verifyNoInteractions(studentService);
    }

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnForbiddenWhenAssistantEditStudent() throws Exception {

        UUID studentId = UUID.randomUUID();

        mockMvc.perform(put("/api/student/{id}",studentId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(StudentTestData.createStudentRequest())))
                .andExpect(status().isForbidden());

        verifyNoInteractions(studentService);
    }

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnForbiddenWhenAssistantDeleteStudent() throws Exception {

        UUID studentId = UUID.randomUUID();

        mockMvc.perform(delete("/api/student/{id}",studentId)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isForbidden());

        verifyNoInteractions(studentService);
    }

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnOkWhenAssistantGetStudent() throws Exception {

        UUID studentId = UUID.randomUUID();

        mockMvc.perform(get("/api/student/{id}",studentId))
                .andExpect(status().isOk());

        verify(studentService).detailUser(studentId);
    }

    @Test
    @WithMockUser(roles = {"ASSISTANT"})
    void shouldReturnOkWhenAssistantSearchStudent() throws Exception {


        mockMvc.perform(get("/api/student")
                        .param("name","Ana")
                        .param("active","true"))
                .andExpect(status().isOk());


        verify(studentService).searchStudent(any(SearchRequestDTO.class));
    }

    @Test
    void shouldReturnOkWhenAssistantCreateWithoutStudent() throws Exception {
        mockMvc.perform(post("/api/student")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());

        verifyNoInteractions(studentService);
    }
}
