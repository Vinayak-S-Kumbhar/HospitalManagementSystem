package com.example.hospitalManagementSystem.controllers;

import com.example.hospitalManagementSystem.DTO.LoginRequestDto;
import com.example.hospitalManagementSystem.DTO.LoginResponseDto;
import com.example.hospitalManagementSystem.DTO.SignupResponseDto;
import com.example.hospitalManagementSystem.Security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthControler {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));

    }

    @PostMapping("/signup")
    public ResponseEntity<SignupResponseDto> signup(@RequestBody LoginRequestDto SignUpRequestDto){
        return ResponseEntity.ok(authService.SignUp(SignUpRequestDto));
    }
}
