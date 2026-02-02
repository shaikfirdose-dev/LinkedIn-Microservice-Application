package com.firdose.linkedinProject.userService.service;

import com.firdose.linkedinProject.userService.dto.LoginRequestDto;
import com.firdose.linkedinProject.userService.dto.SignUpRequestDto;
import com.firdose.linkedinProject.userService.dto.UserDto;

import java.util.Optional;

public interface AuthService {
    UserDto signUp(SignUpRequestDto signUpRequestDto);

    String login(LoginRequestDto loginRequestDto);
}
