package com.example.demoMapStruct.controller;

import com.example.demoMapStruct.dto.UserDTO;
import com.example.demoMapStruct.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
public class UserController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }
    @PostMapping("/user")
    public ResponseEntity<UserDTO> create(@RequestBody UserDTO userDTO) {
        try {
            UserDTO savedUserDTO = userService.createUser(userDTO);
            return ResponseEntity.ok(savedUserDTO);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
