package com.trishacodes.demo.controller;


import com.trishacodes.demo.model.Role;
import com.trishacodes.demo.repository.RoleRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {
    private final RoleRepository repo;

    public RoleController(RoleRepository repo) { this.repo = repo; }

    @GetMapping
    public List<Role> getAll() { return repo.findAll(); }

    @PostMapping
    public Role create(@RequestBody Role r) { return repo.save(r); }

    @PutMapping("/{id}")
    public Role update(@PathVariable Long id, @RequestBody Role r) {
        r.setId(id);
        return repo.save(r);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}
