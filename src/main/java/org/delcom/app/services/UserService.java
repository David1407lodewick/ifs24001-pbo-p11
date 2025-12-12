package org.delcom.app.services;

import org.delcom.app.dto.LoginForm;
import org.delcom.app.dto.RegisterForm;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Penting: jangan instantiate BCrypt sendiri
    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER
    public User register(RegisterForm form) {
        if (userRepository.existsByEmail(form.getEmail())) {
            throw new RuntimeException("Email sudah terdaftar!");
        }

        User user = new User();
        user.setName(form.getName());
        user.setEmail(form.getEmail());
        user.setRole(form.getRole());

        // pakai encoder DI (bisa di-mock)
        user.setPassword(passwordEncoder.encode(form.getPassword()));

        return userRepository.save(user);
    }

    // LOGIN versi LoginForm (dipakai controller)
    public User login(LoginForm form) {
        return login(form.getEmail(), form.getPassword());
    }

    // LOGIN versi email & password (dipakai internal)
    public User login(String email, String rawPassword) {

        User u = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan!"));

        if (!passwordEncoder.matches(rawPassword, u.getPassword())) {
            throw new RuntimeException("Password salah!");
        }

        return u;
    }
}
