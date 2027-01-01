package com.academy.englishacademy.config;

import com.academy.englishacademy.entity.User;
import com.academy.englishacademy.enums.AccountStatus;
import com.academy.englishacademy.enums.Role;
import com.academy.englishacademy.repository.UserRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class OwnerAccountBootstrap implements ApplicationRunner {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final Environment environment;

    public OwnerAccountBootstrap(UserRepository users, PasswordEncoder encoder, Environment environment) {
        this.users = users;
        this.encoder = encoder;
        this.environment = environment;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (users.countByRole(Role.OWNER) > 0) return;
        String email = environment.getProperty("OWNER_EMAIL");
        String password = environment.getProperty("OWNER_PASSWORD");
        String name = environment.getProperty("OWNER_FULL_NAME");
        String phone = environment.getProperty("OWNER_PHONE");
        if (email == null || email.isBlank() || password == null || password.length() < 8
                || name == null || name.isBlank() || phone == null || !phone.matches("[0-9]{10}")) {
            System.out.println("OWNER account not created: configure OWNER_EMAIL, OWNER_PASSWORD (8+ chars), OWNER_FULL_NAME and OWNER_PHONE environment variables.");
            return;
        }
        User owner = new User();
        owner.setFullName(name.trim());
        owner.setEmail(email.trim().toLowerCase());
        owner.setPassword(encoder.encode(password));
        owner.setPhoneNumber(phone);
        owner.setRole(Role.OWNER);
        owner.setStatus(AccountStatus.ACTIVE);
        users.save(owner);
        System.out.println("Initial English Academy OWNER account created from environment settings.");
    }
}
