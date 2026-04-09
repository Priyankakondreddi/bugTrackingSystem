package com.chemiasoft.bugtracking.service;

import java.util.List;

import com.chemiasoft.bugtracking.model.User;

public interface UserServiceInterface {
		User registerUser(User user);
		User getUser(String email);
		List<User> getAllUsers();
		User deleteUser(String email);
		User updateUser(User user);
}
