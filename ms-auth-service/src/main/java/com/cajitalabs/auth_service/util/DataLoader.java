package com.cajitalabs.auth_service.util;

import com.cajitalabs.auth_service.entity.User;
import com.cajitalabs.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
//clase de utileria para cargar un usuario dummy
public class DataLoader implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        //no hace nada momentaneamente
    }
    /*@Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()) {

            User user = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("1234"))
                    .role("USER")
                    .build();

            userRepository.save(user);

        }
    }*/
}
