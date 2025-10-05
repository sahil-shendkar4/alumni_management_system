package com.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.LoginRequest;
import com.DTO.RegisterRequest;
import com.DTO.UpdateUserRequest;
import com.DTO.UserResponse;
import com.service.AlumniService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentocation APIs", description = "All APIs are been Authenticated")
public class AlumniController {

	@Autowired
	private AlumniService as;

	@PostMapping("/registeruser")
	@Operation(summary = "Register a User", description = "User is Registered with provided Details")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "User Registered Successfully"),
			@ApiResponse(responseCode = "400", description = "BAD REQUEST , Invalid Input") })
	public ResponseEntity<?> registerUser(@RequestBody RegisterRequest registerRequest) {

		log.debug("Register Request:-" + registerRequest);

		return new ResponseEntity(as.registerUserInService(registerRequest), HttpStatus.OK);

	}

	@PostMapping("/loginuser")
	@Operation(summary = "Authenticate a User", description = "Authenticate a user and provides a login token")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "User Logged in Successfully"),
			@ApiResponse(responseCode = "401", description = " Invalid Input") })
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
		log.debug("authenticated({})", loginRequest.getEmail());
		return new ResponseEntity(as.authenticate(loginRequest), HttpStatus.OK);
	}

	@Operation(summary = "Get Authenticated User", description = "Retrieves the details of the currently authenticated user.")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Successfully retrieved the authenticated user's details"),
			@ApiResponse(responseCode = "401", description = "Unauthorized - The user is not authenticated") })
	@GetMapping("/me")
	public ResponseEntity<UserResponse> getAuthenticatedUser() {
		log.debug("getAuthenticatedUser()");
		return ResponseEntity.ok(as.getAuthenticatedUser());
	}

	@Operation(summary = "Update User", description = "Updates the user details for the specified user ID.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "User successfully updated"),
			@ApiResponse(responseCode = "400", description = "Bad Request - Invalid input"),
			@ApiResponse(responseCode = "404", description = "User not found") })
	@PutMapping("/updatefield/{id}")
	public ResponseEntity<UserResponse> updateUser(@PathVariable int id,
			@RequestBody UpdateUserRequest updateUserRequest) {
		log.debug("updateUser({}, {})", id, updateUserRequest.getEmail());
		return ResponseEntity.ok(as.updateUserInservice(id, updateUserRequest));
	}

}
