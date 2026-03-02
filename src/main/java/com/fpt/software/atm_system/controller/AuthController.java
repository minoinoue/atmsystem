package com.fpt.software.atm_system.controller;

import com.fpt.software.atm_system.dto.request.AdminRegistrationRequest;
import com.fpt.software.atm_system.dto.request.LoginRequest;
import com.fpt.software.atm_system.entity.Admin;
import com.fpt.software.atm_system.repository.adminRepository;
import com.fpt.software.atm_system.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final adminRepository adminRepo;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register-admin")
    public ResponseEntity<String> registerAdmin(@RequestBody AdminRegistrationRequest req) {
        if (adminRepo.findByUsername(req.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Admin already exists!");
        }
        Admin admin = new Admin();
        admin.setUsername(req.getUsername());
        admin.setPassword(passwordEncoder.encode(req.getPassword())); // Mã hóa mật khẩu
        adminRepo.save(admin);
        return ResponseEntity.ok("Admin registered successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest req) {
        try {
            Authentication auth = authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
            String token = jwtService.generateToken((UserDetails) auth.getPrincipal());
            return ResponseEntity.ok(Map.of("token", token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body(Map.of("error", "Tên đăng nhập hoặc mật khẩu sai."));
        }
    }
}
