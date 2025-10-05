package com.controller;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DTO.AdminRegisterRequest;
import com.DTO.RegisterRequest;
import com.DTO.UserResponse;
import com.service.AlumniService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@Slf4j
@RequestMapping("/api/v1/admin")
public class AdminController {

	@Autowired
	private AlumniService as;

	@Operation(summary = "Create an administrator", description = "Creates a new administrator user. Requires SUPER_ADMIN role.")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Administrator created successfully"),
			@ApiResponse(responseCode = "400", description = "Bad Request - Invalid input") })
	@PreAuthorize("hasRole('SUPER_ADMIN')")
	@PostMapping("/createadmin")
	public ResponseEntity<UserResponse> createAdministrator(@RequestBody @Valid AdminRegisterRequest adminRequest) {
		log.debug("createAdministrator({})", adminRequest.getEmail());
		return new ResponseEntity<>(as.createAdministrator(adminRequest), HttpStatus.CREATED);
	}

//changed
	@PostMapping("/createuser")
	@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
	public ResponseEntity<UserResponse> createUser(@RequestBody @Valid RegisterRequest userRequest) {
		log.debug("createUser({})", userRequest.getEmail());
		return new ResponseEntity<>(as.registerUserInService(userRequest), HttpStatus.CREATED);
	}

}
