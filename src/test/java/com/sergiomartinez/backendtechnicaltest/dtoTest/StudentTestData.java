package com.sergiomartinez.backendtechnicaltest.dtoTest;

public class CreateStudentRequestDTO {

    public static CreateStudentRequestDTO createStudent() {
        return new CreateStudentRequestDTO(
                "Sergio",
                "Martinez Martinez",
                "prueba@prueba.com",
                "666666666",
                "1999-03-12",
                "2026-02-01",
                "C/Lopez",
                "Lorca",
                "30800",

        );
    }

}
