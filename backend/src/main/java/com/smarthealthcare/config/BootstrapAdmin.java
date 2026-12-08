package com.smarthealthcare.config;

import com.smarthealthcare.user.AppUser;
import com.smarthealthcare.user.Role;
import com.smarthealthcare.user.UserRepository;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BootstrapAdmin {

    @Bean
    ApplicationRunner admin(
            AppProperties p,
            UserRepository users,
            PasswordEncoder enc) {

        return args -> {
            if (p.bootstrapAdmin() == null) {
                return;
            }

            String email = p.bootstrapAdmin().email();
            String password = p.bootstrapAdmin().password();
            String name = p.bootstrapAdmin().name();

            if (email == null || email.isBlank()
                    || password == null || password.isBlank()) {
                return;
            }

            if (!users.existsByEmailIgnoreCase(email)) {
                users.save(new AppUser(
                        name == null ? "System Admin" : name,
                        email,
                        enc.encode(password),
                        Role.ADMIN,
                        null
                ));
            }
        };
    }
}
