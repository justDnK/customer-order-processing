package com.daniel.graduation_project.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.daniel.graduation_project.model.user_models.USER_ROLE;
import com.daniel.graduation_project.model.user_models.User;
import com.daniel.graduation_project.repository.user_repository.UserRepository;

@Component 
public class InitialAdminLoader implements CommandLineRunner {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    @Value("${app.initial-admin.name}")
    private String adminName;

    @Value("${app.initial-admin.password}")
    private String adminPassword;

    @Value("${app.initial-admin.email}")
    private String adminEmail;

    public InitialAdminLoader(
        UserRepository userRepository, 
        PasswordEncoder passwordEncoder) {
            this.userRepository = userRepository;
            this.passwordEncoder = passwordEncoder;
    }

    @Override 
    @Transactional 
    public void run(String... args) {
        if(userRepository.existsByRole(USER_ROLE.ROLE_ADMIN)) {
            return;
        }

        User admin = new User();

        admin.setName(adminName);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setEmail(adminEmail);
        admin.setUserRole(USER_ROLE.ROLE_ADMIN);

        userRepository.save(admin);

    }


}
