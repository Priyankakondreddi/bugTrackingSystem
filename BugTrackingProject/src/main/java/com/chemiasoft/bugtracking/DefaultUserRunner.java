package com.chemiasoft.bugtracking;

import java.util.Base64;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.repository.UserRepository;
import com.chemiasoft.bugtracking.utility.Role;

@Component
public class DefaultUserRunner implements CommandLineRunner {

    private final UserRepository userRepo;

    public DefaultUserRunner(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void run(String... args){
        // Check if default admin exists
        if (userRepo.findUserByEmail("admin@chemiasoft.com") == null) {

            User admin = new User();
            admin.setUserName("Default Admin");
            admin.setEmail("admin@chemiasoft.com");

            // Base64 encoding password
            String encodedPassword = Base64.getEncoder()
                                           .encodeToString("admin123".getBytes());
            admin.setPassword(encodedPassword);
            admin.setRole(Role.ADMIN); 
            admin.setUserActive(true);

         // persist to database
            userRepo.save(admin); 

        } 
    }
}
