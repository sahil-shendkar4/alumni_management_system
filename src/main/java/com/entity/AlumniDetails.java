package com.entity;

import java.time.LocalDateTime;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.validation.constraints.Size;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.enumuser.UserCurrentStatus;
//import com.security.CustomUserService;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Slf4j
public class AlumniDetails implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

//	@Column(name = "username", nullable = false)
//	private String username;

	@JoinColumn(name = "Role_Id", referencedColumnName = "id", nullable = false)
	@ManyToOne(cascade = CascadeType.REMOVE)
	private Role role;

	@Column(name = "first_name", nullable = false, length = 50)
	private String firstName;

	@Column(name = "last_name", nullable = false, length = 50)
	private String lastName;

	@Column(name = "middle_name", nullable = false, length = 50)
	private String middleName;

	@Column(name = "email", nullable = false, unique = true, length = 100)
	private String email;

	@Column(name = "mobile_number", nullable = false, unique = true, length = 15)
	private String mobileNumber;

	@Column(name = "branch", nullable = false, length = 50)
	private String branch;

	@Enumerated(EnumType.STRING)
	@Column(name = "user_current_status", nullable = false)
	private UserCurrentStatus userCurrentStatus;

	@Column(name = "year_of_passing", nullable = false)
	private int yearOfPassing;

	@Column(name = "organisation_name", length = 100)
	private String nameOfOrganisation;

	@Column(name = "area_of_work", length = 100)
	private String areaOfWork;

	@Column(name = "password", nullable = false)
	@Size(min = 3)
	private String password;

	@Column(name = "years_of_experience")
	private int yearsOfExperience;

	@Column(name = "higher_education", length = 100)
	private String higherEducation;

	@CreationTimestamp
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at", nullable = false)
	private LocalDateTime updatedAt;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		log.debug("getAuthorities()");
		SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role.getName().toString());
		return java.util.Collections.singletonList(authority);
	}

	@Override
	public boolean isAccountNonExpired() {
		log.debug("isAccountNonExpired()");
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		log.debug("isAccountNonLocked()");
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		log.debug("isCredentialsNonExpired()");
		return true;
	}

	@Override
	public boolean isEnabled() {
		log.debug("isEnabled()");
		return true;

	}

	public String getUsername() {
		return email; // username = email
	}

	@Override
	public String getPassword() {

		return password;
	}

}
