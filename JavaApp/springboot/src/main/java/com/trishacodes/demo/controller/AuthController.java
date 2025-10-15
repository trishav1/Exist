package com.trishacodes.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.trishacodes.demo.model.Employee;
import com.trishacodes.demo.repository.EmployeeRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final EmployeeRepository empRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthController(EmployeeRepository empRepo, PasswordEncoder passwordEncoder) {
        this.empRepo = empRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");
        
        Employee emp = empRepo.findByEmail(email);
        Map<String, Object> response = new HashMap<>();
        
        System.out.println("Found employee: " + (emp != null)); // DEBUG
        if (emp != null) {
            //System.out.println("Password from DB: " + emp.getPassword()); // DEBUG
            System.out.println("Matches: " + passwordEncoder.matches(password, emp.getPassword())); // DEBUG
        }
        
        if (emp != null && passwordEncoder.matches(password, emp.getPassword())) {
            String role = emp.getRole() != null ? emp.getRole().getName() : "EMPLOYEE";
            response.put("success", true);
            response.put("employeeId", emp.getId());
            response.put("name", emp.getName());
            response.put("email", emp.getEmail());
            response.put("role", role);
            response.put("message", "Login successful");
        } else {
            response.put("success", false);
            response.put("message", "Invalid credentials");
        }
        
        return response;
    }

    @GetMapping("/profile/{email}")
    public Employee getProfile(@PathVariable String email) {
        return empRepo.findByEmail(email);
    }
}