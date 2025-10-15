package com.trishacodes.demo.controller;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.trishacodes.demo.model.Employee;
import com.trishacodes.demo.model.Role;
import com.trishacodes.demo.repository.EmployeeRepository;
import com.trishacodes.demo.repository.RoleRepository;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeRepository repo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;

    public EmployeeController(EmployeeRepository repo, RoleRepository roleRepo, 
                            PasswordEncoder passwordEncoder) { 
        this.repo = repo; 
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<Employee> getAll() { return repo.findAll(); }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) { 
        return repo.findById(id).orElse(null); 
    }

    @PostMapping
    public Employee create(@RequestBody Employee e) { 
        // Encode password before saving
        if (e.getPassword() != null) {
            e.setPassword(passwordEncoder.encode(e.getPassword()));
        }
        return repo.save(e); 
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {
        e.setId(id);
        if (e.getPassword() != null && !e.getPassword().isEmpty()) {
            e.setPassword(passwordEncoder.encode(e.getPassword()));
        }
        return repo.save(e);
    }

    @PutMapping("/{employeeId}/assign-role/{roleId}") 
    public Employee assignRole(@PathVariable Long employeeId, @PathVariable Long roleId) {
        Employee emp = repo.findById(employeeId).orElse(null);
        Role role = roleRepo.findById(roleId).orElse(null);
        if (emp != null && role != null) {
            emp.setRole(role);
            return repo.save(emp);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}