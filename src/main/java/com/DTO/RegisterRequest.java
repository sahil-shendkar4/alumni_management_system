package com.DTO;

import javax.validation.constraints.Email;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import org.springframework.validation.annotation.Validated;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Builder
@AllArgsConstructor
@Slf4j
@Validated
@NoArgsConstructor
@Data
public class RegisterRequest {

//	@JsonProperty(value = "username")
//	@NotBlank
//	@Schema(example = "sahil123")
//	private String username;

	@JsonProperty(value = "first_name")
	@NotBlank
	@Schema(example = "sahil")
	private String firstName;

	@JsonProperty(value = "branch")
	@NotBlank
	@Schema(example = "entc")
	private String branch;

	@JsonProperty(value = "middle_name")
	@NotBlank
	@Schema(example = "vijay")
	private String middleName;

	@JsonProperty(value = "last_name")
	@NotBlank
	@Schema(example = "shendkar")
	private String lastName;

	@JsonProperty(value = "email")
	@NotEmpty
	@Email(message = "Invalid email format")
	@Schema(example = "sahil4@gmail.com")
	private String email;

	@JsonProperty(value = "mobile_number")
	@NotEmpty
	@Schema(example = "9044667431")
	private String mobileNumber;

	@JsonProperty(value = "area_of_work")
	@NotEmpty
	@Schema(example = "Developer")
	private String areaOfWork;

	@JsonProperty(value = "organisation_name")
	@NotBlank
	@Schema(example = "JSPM RSCOE")
	private String nameOfOrganisation;

	@JsonProperty(value = "higher_education")
	@NotBlank
	@Schema(example = "B-Tech")
	private String higherEducation;

	@JsonProperty(value = "year_of_passing")
	@Min(value = 1900, message = "Year must be after 1900")
	@Max(value = 2100, message = "Year must be before 2100")
	@Schema(example = "2025")
	private int yearOfPassing;

	@JsonProperty(value = "password")
	@NotBlank
	@Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
	@Schema(example = "sahil123")
	private String password;

}
