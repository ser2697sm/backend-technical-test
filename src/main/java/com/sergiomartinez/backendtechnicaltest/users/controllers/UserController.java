package com.sergiomartinez.backendtechnicaltest.users.controllers;

import com.sergiomartinez.backendtechnicaltest.users.service.UserServiceImpl;
import com.sergiomartinez.backendtechnicaltest.users.dto.CreateUserRequestDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserServiceImpl userService;

    public UserController(UserServiceImpl userService) {
        this.userService = userService;
    }

//    @GetMapping()
//    public ResponseEntity<?> getUsers() {
//        return ResponseEntity.ok(userService.listUsers());
//    }

    @PostMapping()
    public ResponseEntity<?> createUser(@RequestBody @Valid CreateUserRequestDTO createUserRequestDTO) {
        return ResponseEntity.ok(userService.createUser(createUserRequestDTO));
    }
}
