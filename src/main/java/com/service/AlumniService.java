package com.service;

import javax.validation.Valid;

import com.DTO.AdminRegisterRequest;
import com.DTO.LoginRequest;
import com.DTO.LoginResponse;
import com.DTO.RegisterRequest;
import com.DTO.UpdateUserRequest;
import com.DTO.UserResponse;

public interface AlumniService {

	UserResponse registerUserInService(RegisterRequest registerRequest);

	LoginResponse authenticate(LoginRequest loginRequest);

	public UserResponse getAuthenticatedUser();

	UserResponse updateUserInservice(int id, @Valid UpdateUserRequest registerRequest);

	UserResponse createAdministrator(@Valid AdminRegisterRequest adminRequest);

}
