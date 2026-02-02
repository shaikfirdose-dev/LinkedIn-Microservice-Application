package com.firdose.linkedinProject.userService.service.impl;

import com.firdose.linkedinProject.userService.dto.LoginRequestDto;
import com.firdose.linkedinProject.userService.dto.SignUpRequestDto;
import com.firdose.linkedinProject.userService.dto.UserDto;
import com.firdose.linkedinProject.userService.entity.User;
import com.firdose.linkedinProject.userService.exception.BadRequestException;
import com.firdose.linkedinProject.userService.repository.UserRepository;
import com.firdose.linkedinProject.userService.service.AuthService;
import com.firdose.linkedinProject.userService.utils.BCrypt;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final JwtService jwtService;

    @Override
    public UserDto signUp(SignUpRequestDto signUpRequestDto) {
        log.info("SignUp request received for email: {}", signUpRequestDto.getEmail());
        boolean exists = userRepository.existsByEmail(signUpRequestDto.getEmail());
        if (exists) {
            log.warn("Email already in use: {}", signUpRequestDto.getEmail());
            throw new BadRequestException("User already exists");
        }
        User user = modelMapper.map(signUpRequestDto, User.class);
        user.setPassword(BCrypt.hashPassword(signUpRequestDto.getPassword()));
        User savedUser = userRepository.save(user);
        log.info("User registered successfully with email: {}", savedUser.getEmail());
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public String login(LoginRequestDto loginRequestDto) {
        log.info("Login request for user with email: {}", loginRequestDto.getEmail());

        User user = userRepository.findByEmail(loginRequestDto.getEmail())
                .orElseThrow(() ->
                        new BadRequestException("Incorrect Email or Password")
                );

        boolean isPasswordMatch = BCrypt.matchPassword(loginRequestDto.getPassword(), user.getPassword());

        if (!isPasswordMatch) {
            log.error("Incorrect Email or Password");
            throw new BadRequestException("Incorrect Email or Password");
        }


        String token = jwtService.generateToken(user);
        log.info("Login successful for user with email: {}", loginRequestDto.getEmail());
        return token;
    }
}
