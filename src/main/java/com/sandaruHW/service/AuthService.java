package com.sandaruHW.service;

import com.sandaruHW.exceptions.UserException;
import com.sandaruHW.payload.dto.UserDto;
import com.sandaruHW.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto);
}
