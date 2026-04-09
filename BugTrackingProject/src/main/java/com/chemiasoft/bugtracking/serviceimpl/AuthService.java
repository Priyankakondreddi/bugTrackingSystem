package com.chemiasoft.bugtracking.serviceimpl;

import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.dto.UserLoginDto;
import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.IncorrectPasswordException;
import com.chemiasoft.bugtracking.exception.InvalidStateException;
import com.chemiasoft.bugtracking.model.Session;
import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.repository.UserRepository;
import com.chemiasoft.bugtracking.repository.UserSessionRepo;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private UserSessionRepo sessionRepo;


	// LOGIN
	public Session login(UserLoginDto userLoginDto) {

		User existingUser = userRepo.findUserByEmail(userLoginDto.getUserEmail());

		if (existingUser == null || !existingUser.getUserActive()) {
			throw new EntityNotFoundException("No account found with email: " + userLoginDto.getUserEmail());
		}
		System.out.println(userLoginDto.getPassword());
		
		String encodedPassword=existingUser.getPassword();
		byte[] decodedBytes = Base64.getDecoder().decode(encodedPassword);
		String decodedPassword = new String(decodedBytes);
		System.out.println("decoded"+decodedPassword);
		if (!userLoginDto.getPassword().equals(decodedPassword)) {
			throw new IncorrectPasswordException("Incorrect password. Please try again.");
		}

		Session session = new Session();
		session.setUser(existingUser);
		session.setLastActivityTime(LocalDateTime.now());
		session.setLogoutTime(null);
		session=sessionRepo.save(session);
		 return session;
	}
	public String logout(Long sessionId) {

	    Session session = sessionRepo.findById(sessionId)
	        .orElseThrow(() -> new EntityNotFoundException("Session not found"));

	    if (!session.getIsActive()) {
	        throw new InvalidStateException("User already logged out");
	    }

	    session.setLogoutTime(LocalDateTime.now());
	    session.setIsActive(false);

	    sessionRepo.save(session);

	    return "User logged out successfully";
	}


}