package com.chemiasoft.bugtracking.model;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.chemiasoft.bugtracking.utility.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
	@Id
	@Column(name = "userId")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;

	@Column(name = "userName", nullable = false)
	private String userName;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	@Column(name = "password", nullable = false)
	private String password;

	@Enumerated(EnumType.STRING) 
	@Column(name = "designation", nullable = false) 
	private Role role;
	
	@CreationTimestamp
	@Column(name="RegisteredOn")
	private LocalDate registeredOn;

	@Column(name="isUserActive", nullable=false)
	private Boolean userActive;
	
}
