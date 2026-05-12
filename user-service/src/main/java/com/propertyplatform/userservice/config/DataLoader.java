package com.propertyplatform.userservice.config;

import com.propertyplatform.userservice.entity.User;
import com.propertyplatform.userservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

/**
 * Loads sample users on startup for easy testing.
 */
@Configuration
public class DataLoader {

    private User createUser(String name, String email, String password, String role, PasswordEncoder encoder) {
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPassword(encoder.encode(password));
        u.setRole(role);
        return u;
    }

    @Bean
    @SuppressWarnings("null")
    CommandLineRunner loadSampleUsers(UserRepository repository, PasswordEncoder encoder) {
        return args -> {
            if (repository.count() > 0) return;

            System.out.println("Loading sample users...");

            List<User> users = List.of(
                createUser("Rahul Mehta", "rahul@realestate.com", "agent123", "AGENT", encoder),
                createUser("Priya Singh", "priya@realestate.com", "agent123", "AGENT", encoder),
                createUser("Arjun Patel", "arjun@gmail.com", "user123", "USER", encoder)
            );

            repository.saveAll(users);
            System.out.println("Loaded " + users.size() + " sample users!");
            System.out.println("  Agent login: rahul@realestate.com / agent123");
            System.out.println("  User login:  arjun@gmail.com / user123");
        };
    }
}
