package org.delcom.app.controllers;

import org.delcom.app.dto.LoginForm;
import org.delcom.app.dto.RegisterForm;
import org.delcom.app.entities.AuthToken;
import org.delcom.app.entities.User;
import org.delcom.app.services.AuthTokenService;
import org.delcom.app.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthTokenService authTokenService;

    // POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterForm form) {
        try {
            User user = userService.register(form);
            return ResponseEntity.ok(Map.of("message", "Register berhasil", "userId", user.getId()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginForm form) {
        try {
            User user = userService.login(form);
            AuthToken token = authTokenService.createToken(user.getId());
            
            Map<String, Object> response = new HashMap<>();
            response.put("token", token.getToken());
            response.put("role", user.getRole());
            response.put("name", user.getName());
            
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(Map.of("error", "Email atau Password salah"));
        }
    }
    
    // POST /api/auth/logout (Butuh userId dari token/header)
    // Implementasi logout biasanya di handle client dengan menghapus token, 
    // tapi bisa juga di server dengan menghapus token di DB.
}