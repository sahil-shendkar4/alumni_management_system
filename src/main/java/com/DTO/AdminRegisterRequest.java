package com.DTO;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AdminRegisterRequest {

	@JsonProperty("username")
	@NotBlank
	@Schema(example = "admin123")
	private String username;

	@JsonProperty("first_name")
	@NotBlank
	@Schema(example = "Admin")
	private String firstName;

	@JsonProperty("last_name")
	@NotBlank
	@Schema(example = "User")
	private String lastName;

	@JsonProperty("email")
	@NotEmpty
	@Email(message = "Invalid email format")
	@Schema(example = "admin@gmail.com")
	private String email;

	@JsonProperty("mobile_number")
	@NotEmpty
	@Schema(example = "9876543210")
	private String mobileNumber;

	@JsonProperty("password")
	@NotBlank
	@Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
	@Schema(example = "admin@123")
	private String password;
}
