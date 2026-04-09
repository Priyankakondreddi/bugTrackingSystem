package com.chemiasoft.bugtracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.responsedto.UserResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.UserServiceImpl;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/users")
@CrossOrigin(origins="http://localhost:4200")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    // Register a new user
    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody User user) {
        User savedUser = userService.registerUser(user);
        if(savedUser==null) {
       	 throw new BadResponseException("failed to save user with username:"+user.getEmail());
        }
        return ResponseEntity.ok(new UserResponseDto("saved user successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,savedUser));
   }

    // Update user
    @PutMapping("/update")
    public ResponseEntity<UserResponseDto> updateUser(@RequestBody User user) {
        User updatedUser = userService.updateUser(user);
        if(updatedUser==null) {
          	 throw new BadResponseException("failed to updtae user with username:"+user.getEmail());
           }
           return ResponseEntity.ok(new UserResponseDto("updated user successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,updatedUser));
      }
    // Get a user by email
    @GetMapping("/{email}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable String email) {
    	User user = userService.getUser(email);
    	 if(user==null) {
          	 throw new BadResponseException("failed to fetch user with email:"+email);
           }
           return ResponseEntity.ok(new UserResponseDto("fetched user successfully",200,StatusCodes.SUCCESS,user));
      }
    // List all users
    @GetMapping("/all")
    public ResponseEntity<UserResponseDto> getAllUsers() {
        List<User> users = userService.getAllUsers();
          return ResponseEntity.ok(new UserResponseDto("got allusers successfully",200,StatusCodes.SUCCESS,users));
     }

    // Soft delete user by email
    @DeleteMapping("/delete/{email}")
    public ResponseEntity<UserResponseDto> deleteUser(@PathVariable String email) {
        User deleteUser = userService.deleteUser(email);
        if(deleteUser==null) {
         	 throw new BadResponseException("failed to delete user with email:"+email);
          }
          return ResponseEntity.ok(new UserResponseDto("deleted user successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,deleteUser));
     }
}