package com.medical.controller;

import com.medical.entity.User;
import com.medical.entity.UserRole;
import com.medical.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Optional<User> user = userService.login(
                request.getUsername(),
                request.getPassword(),
                UserRole.valueOf(request.getRole().toUpperCase())
        );

        if (user.isPresent()) {
            User u = user.get();
            Map<String, Object> result = new HashMap<>();
            result.put("id", u.getId());
            result.put("username", u.getUsername());
            result.put("name", u.getName());
            result.put("role", u.getRole().name());
            result.put("gender", u.getGender());
            result.put("age", u.getAge());
            result.put("phone", u.getPhone());
            result.put("idCard", u.getIdCard());
            result.put("department", u.getDepartment());
            result.put("title", u.getTitle());
            result.put("specialty", u.getSpecialty());
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(401).body(Map.of("error", "用户名、密码或角色不匹配"));
    }

    public static class LoginRequest {
        private String username;
        private String password;
        private String role;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getRole() { return role; }
        public void setRole(String role) { this.role = role; }
    }
}
