package com.chemiasoft.bugtracking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.dto.UserLoginDto;
import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.Session;
import com.chemiasoft.bugtracking.responsedto.SessionResponseDto;
import com.chemiasoft.bugtracking.responsedto.UserResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.AuthService;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="http://localhost:4200")
public class AuthController {

	@Autowired
	private AuthService authService;
	

	// LOGIN
	@PostMapping("/login")
	public ResponseEntity<SessionResponseDto> login(@RequestBody UserLoginDto userLoginDto) {
		
		System.out.println(userLoginDto.getUserEmail()+"  "+userLoginDto.getPassword());
		Session session = authService.login(userLoginDto);
		if (session != null) {

			return ResponseEntity.ok(new SessionResponseDto("Login successful", HttpStatus.CREATED.value(), StatusCodes.SUCCESS,session));
		}
		throw new BadResponseException("user session not exist");
	}

	// LOGOUT
	@PostMapping("/logout/{sessionId}")
	public ResponseEntity<UserResponseDto> logout(@PathVariable Long sessionId) {
		String logout = authService.logout(sessionId);

		if (logout != null && !logout.isBlank()) {

			return ResponseEntity.ok(new UserResponseDto("Logout successful", HttpStatus.CREATED.value(), StatusCodes.SUCCESS));
		}

		throw new BadResponseException("User session does not exist");
	}
	
	
	
}