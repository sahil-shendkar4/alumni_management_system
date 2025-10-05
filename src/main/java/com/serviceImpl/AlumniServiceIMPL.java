package com.serviceImpl;

import java.time.Instant;

import javax.validation.Valid;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.DTO.AdminRegisterRequest;
import com.DTO.LoginRequest;
import com.DTO.LoginResponse;
import com.DTO.RegisterRequest;
import com.DTO.UpdateUserRequest;
import com.DTO.UserResponse;
import com.entity.AlumniDetails;
import com.entity.Role;
import com.enumuser.RolesEnum;
import com.enumuser.UserCurrentStatus;
import com.exception.ResourceNotFoundException;
import com.exception.UserAlreadyExistException;
import com.repository.RoleRepo;
import com.repository.UserRepository;
import com.service.AlumniService;
import com.service.JWTService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AlumniServiceIMPL implements AlumniService {

	
	
	@Autowired
	private UserRepository ur;

	@Autowired
	private RoleRepo rr;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JWTService jwtservice;

	@Override
	public UserResponse registerUserInService(RegisterRequest registerRequest) {

		log.info("Register Request :" + registerRequest);

		if (ur.existsByEmail(registerRequest.getEmail())) {
			throw new UserAlreadyExistException("User Already Exists with :" + registerRequest.getEmail());
		}

		ModelMapper model1 = new ModelMapper();
		AlumniDetails details = model1.map(registerRequest, AlumniDetails.class);

		log.info("User im DB:" + details);

		Role findByName = rr.findByName(RolesEnum.USER).get();

		details.setUserCurrentStatus(UserCurrentStatus.HIGHER_EDUCATION);
		details.setRole(findByName);

		details.setPassword(passwordEncoder.encode(registerRequest.getPassword()));

		AlumniDetails save = ur.save(details);

		log.info("After assigning Role" + save);
		log.info("Role:" + findByName.getName());

		UserResponse urRes = new UserResponse();

		ModelMapper model = new ModelMapper();
		UserResponse userresponse = model.map(save, UserResponse.class);

		return userresponse;

	}

	@Override
	public LoginResponse authenticate(LoginRequest loginRequest) {

		System.out.println(loginRequest);

		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

		AlumniDetails details = ur.findByEmail(loginRequest.getEmail())
				.orElseThrow(() -> new UsernameNotFoundException(loginRequest.getEmail()));

		Instant currentDate = Instant.now();
		AlumniDetails updatedUser = ur.save(details);

		String jwtToken = jwtservice.generateToken(updatedUser);

		return LoginResponse.builder().userID(String.valueOf(details.getId())).token(jwtToken)
				.expiresAt(currentDate.plusMillis(jwtservice.getExpirationTime()).toString()).build();

	}

	@Override
	public UserResponse getAuthenticatedUser() {
		log.debug("getAuthenticatedUser()");
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		AlumniDetails currentUser = (AlumniDetails) authentication.getPrincipal();
		log.info("User found with email: {}", currentUser.getEmail());

		ModelMapper map = new ModelMapper();
		UserResponse ur = map.map(currentUser, UserResponse.class);
		return ur;
	}

	@Transactional
	@Override
	public UserResponse updateUserInservice(int id, @Valid UpdateUserRequest updateUserRequest) {
		AlumniDetails user = ur.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User NOT FOUND WITH ID:" + id));

		// Get the old password before updating other fields
		String oldPassword = user.getPassword();

		// 2. Update only if values are provided in the request
		if (updateUserRequest.getEmail() != null) {
			user.setEmail(updateUserRequest.getEmail());
		}
		if (updateUserRequest.getFirstName() != null) {
			user.setFirstName(updateUserRequest.getFirstName());
		}
		if (updateUserRequest.getMiddleName() != null) {
			user.setMiddleName(updateUserRequest.getMiddleName());
		}
		if (updateUserRequest.getMobileNumber() != null) {
			user.setMobileNumber(updateUserRequest.getMobileNumber());
		}
//		if (updateUserRequest.getUsername() != null) {
//			user.setUsername(updateUserRequest.getUsername());
//		}
		if (updateUserRequest.getBranch() != null) {
			user.setBranch(updateUserRequest.getBranch());
		}
		if (updateUserRequest.getYearOfPassing() != null) {
			user.setYearOfPassing(updateUserRequest.getYearOfPassing());
		}
		if (updateUserRequest.getHigherEducation() != null) {
			user.setHigherEducation(updateUserRequest.getHigherEducation());
		}
		if (updateUserRequest.getAreaOfWork() != null) {
			user.setAreaOfWork(updateUserRequest.getAreaOfWork());
		}
		if (updateUserRequest.getNameOfOrganisation() != null) {
			user.setNameOfOrganisation(updateUserRequest.getNameOfOrganisation());
		}
		// Correctly handle the password field for Java 8
		if (StringUtils.hasText(updateUserRequest.getPassword())) {
			user.setPassword(updateUserRequest.getPassword());
		} else {
			// Restore the old password if it wasn't provided or was blank
			user.setPassword(oldPassword);
		}

		AlumniDetails save = ur.save(user);
		log.info("User updated: {}", save);

		ModelMapper map = new ModelMapper();

		return map.map(save, UserResponse.class);
	}

	@Transactional
	@Override
	public UserResponse createAdministrator(AdminRegisterRequest adminRequest) {

//		1. Existence check using Emails.

		if (ur.existsByEmail(adminRequest.getEmail())) {
			throw new UserAlreadyExistException(adminRequest.getEmail());
		}

//		2. Attach Role

		Role role = rr.findByName(RolesEnum.ADMIN).get();

		ModelMapper map = new ModelMapper();
		AlumniDetails user = map.map(adminRequest, AlumniDetails.class);

		// 4. Set defaults for Admin
		user.setBranch("N/A");
		user.setMiddleName("N/A");
		user.setHigherEducation("N/A");
		user.setNameOfOrganisation("N/A");
		user.setAreaOfWork("ADMIN"); // Important
		user.setYearOfPassing(0);
		user.setUserCurrentStatus(UserCurrentStatus.OTHER);

		user.setRole(role);
		user.setPassword(passwordEncoder.encode(adminRequest.getPassword()));
//		user.setBlacklisted(true);

//		4. Add User

		AlumniDetails save = ur.save(user);

		UserResponse ur = map.map(save, UserResponse.class);

		return ur;
	}

}
