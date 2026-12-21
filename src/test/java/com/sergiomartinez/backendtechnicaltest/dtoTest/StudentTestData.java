package com.sergiomartinez.backendtechnicaltest.dtoTest;

import com.sergiomartinez.backendtechnicaltest.courses.CourseNameEnum;
import com.sergiomartinez.backendtechnicaltest.courses.dto.CourseDTO;
import com.sergiomartinez.backendtechnicaltest.students.dto.CreateStudentRequestDTO;

import java.time.LocalDate;

public class StudentTestData {

    public static CreateStudentRequestDTO createStudentRequest() {
        return new CreateStudentRequestDTO(
                "Sergio",                              // name
                "Martinez Martinez",                   // surnames
                "sergio.test@example.com",             // email
                "666666666",                           // phone_number
                LocalDate.of(1999, 3, 12),             // birthdate
                LocalDate.of(2026, 2, 1),              // start_date
                "Calle Lopez 1",                       // address_street
                "Lorca",                               // address_city
                "30800",                               // address_postal_code
                "Ana Martinez",                        // emergency_contact_name
                "600999111",                           // emergency_contact_phone
                new CourseDTO(CourseNameEnum.BACKEND), // course
                "Test student",                        // notes
                true                                   // active
        );
    }

}
