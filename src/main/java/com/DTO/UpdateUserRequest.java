package com.DTO;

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
@NoArgsConstructor
@Data
public class UpdateUserRequest {

//	@JsonProperty(value = "username")
//	@Schema(example = "johndoe")
//	private String username;

	@JsonProperty(value = "first_name")
	@Schema(example = "John")
	private String firstName;

	@JsonProperty(value = "middle_name")
	@Schema(example = "Fitzgerald")
	private String middleName;

	@JsonProperty(value = "last_name")
	@Schema(example = "Doe")
	private String lastName;

	@JsonProperty(value = "email")
	@Schema(example = "johndoe@example.com")
	private String email;

	@JsonProperty(value = "mobile_number")
	@Schema(example = "1234567890")
	private String mobileNumber;

	@JsonProperty(value = "branch")
	@Schema(example = "Computer Science")
	private String branch;

	@JsonProperty(value = "year_of_passing")
	@Schema(example = "2020")
	private Integer yearOfPassing;

	@JsonProperty(value = "higher_education")
	@Schema(example = "Master's Degree")
	private String higherEducation;

	@JsonProperty(value = "area_of_work")
	@Schema(example = "Software Development")
	private String areaOfWork;

	@JsonProperty(value = "organisation_name")
	@Schema(example = "Tech Corp Inc.")
	private String nameOfOrganisation;

	@JsonProperty(value = "password")
	@Schema(example = "mySecurePassword123")
	private String password;
}
