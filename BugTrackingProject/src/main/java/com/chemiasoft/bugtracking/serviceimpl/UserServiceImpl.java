package com.chemiasoft.bugtracking.serviceimpl;

import java.util.Base64;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.InvalidStateException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.repository.AssignedBugRepository;
import com.chemiasoft.bugtracking.repository.UserRepository;
import com.chemiasoft.bugtracking.service.UserServiceInterface;

@Service
public class UserServiceImpl implements UserServiceInterface {

	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private AssignedBugRepository assignedBugRepo;

	@Override
	public User registerUser(User user) {
		if (user.getEmail() == null || user.getEmail().isBlank() || 
			    user.getPassword() == null || user.getPassword().isBlank()) {
			    throw new IllegalArgumentException("Password and email should not be empty");
			}

		// Encode password using Base64
		String encodedPassword = Base64.getEncoder().encodeToString(user.getPassword().getBytes());
		user.setPassword(encodedPassword);

		return userRepo.save(user);
	}

	@Override
	public User updateUser(User user) {

	    if (user == null) {
	        throw new IllegalArgumentException("User object cannot be null");
	    }
	    
	    // Check if at least one field is provided for update
	    if (user.getEmail() == null && user.getPassword() == null && user.getUserName() == null && user.getRole()==null) {
	        throw new IllegalArgumentException("At least one field must be provided to update");
	    }

	    User existingUser = getUser(user.getEmail());

	    if (user.getEmail() != null && !user.getEmail().isBlank()) {
	        existingUser.setEmail(user.getEmail());
	    }

	    if (user.getPassword() != null && !user.getPassword().isBlank()) {
	        String encodedPassword = Base64.getEncoder().encodeToString(user.getPassword().getBytes());
	        existingUser.setPassword(encodedPassword);
	    }

	    if (user.getUserName() != null && !user.getUserName().isBlank()) {
	        existingUser.setUserName(user.getUserName());
	    }
	    if(user.getRole() != null) {
	    	existingUser.setRole(user.getRole());
	    }

	    return userRepo.save(existingUser);
	}
	@Override
	public User deleteUser(String email) {
		// Check if user exists before deleting
		User user=getUser(email);
		
	    // Check if user has assigned bugs
	    if (assignedBugRepo.existsByUser(user)) {
	        throw new InvalidStateException("User cannot be deleted, because bugs are assigned.");
	    }
		user.setUserActive(false);
		
		return userRepo.save(user);
	}

	@Override
	public User getUser(String email) {
		if (email == null || email.isBlank()) {
			throw new IllegalArgumentException("Email should not be empty");
		}
		User userByEmail = userRepo.findUserByEmail(email);
		if(userByEmail==null) {
			throw new EntityNotFoundException("No user found with mail:"+email);
		}
		return userRepo.findUserByEmail(email);
	}

	@Override
	public List<User> getAllUsers() {
		List<User> users = userRepo.findAll();
        
		if (users.isEmpty()) {
			throw new ResourceNotFoundException("No users found");
		}
		return users;
	}
}