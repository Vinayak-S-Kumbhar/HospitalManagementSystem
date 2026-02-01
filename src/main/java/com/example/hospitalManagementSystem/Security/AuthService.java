package com.example.hospitalManagementSystem.Security;

import com.example.hospitalManagementSystem.DTO.LoginRequestDto;
import com.example.hospitalManagementSystem.DTO.LoginResponseDto;
import com.example.hospitalManagementSystem.DTO.SignupResponseDto;
import com.example.hospitalManagementSystem.Repository.UserRepository;
import com.example.hospitalManagementSystem.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );
        User user = (User) authentication.getPrincipal();

        String token = authUtils.genreteAccessToken(user);

        return new LoginResponseDto(token,user.getId());
    }

    public SignupResponseDto SignUp(LoginRequestDto signUpRequestDto) {
        User user = userRepository.findByUsername(signUpRequestDto.getUsername()).orElse(null);

        if(user != null) throw new IllegalArgumentException("User Already exist");

        User u = User.builder()
                .username(signUpRequestDto.getUsername())
                .password(passwordEncoder.encode(signUpRequestDto.getPassword()))
                .build();

        user = userRepository.save(u);

        return new SignupResponseDto(user.getId(),user.getUsername());
    }
}


