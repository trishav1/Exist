package com.trishacodes.demo.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.trishacodes.demo.model.Employee;
import com.trishacodes.demo.model.Ticket;
import com.trishacodes.demo.repository.EmployeeRepository;
import com.trishacodes.demo.repository.TicketRepository;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final TicketRepository repo;
    private final EmployeeRepository empRepo;

    public TicketController(TicketRepository repo, EmployeeRepository empRepo) { 
        this.repo = repo; 
        this.empRepo = empRepo;
    }

    @GetMapping
    public List<Ticket> getAll() { return repo.findAll(); }

    @GetMapping("/{id}")  // ← ADD THIS
    public Ticket getById(@PathVariable Long id) { 
        return repo.findById(id).orElse(null); 
    }

    @GetMapping("/created-by/{createdBy}")  // ← ADD THIS
    public List<Ticket> getByCreator(@PathVariable String createdBy) {
        return repo.findAll().stream()
            .filter(t -> createdBy.equals(t.getCreatedBy()))
            .collect(Collectors.toList());
    }

    @GetMapping("/assigned-to/{employeeId}")  // ← ADD THIS
    public List<Ticket> getByAssignee(@PathVariable Long employeeId) {
        return repo.findAll().stream()
            .filter(t -> t.getAssignee() != null && t.getAssignee().getId().equals(employeeId))
            .collect(Collectors.toList());
    }

    @PostMapping
    public Ticket create(@RequestBody Ticket t) { 
        t.setCreatedDate(LocalDateTime.now());
        return repo.save(t); 
    }

    @PutMapping("/{id}")
    public Ticket update(@PathVariable Long id, @RequestBody Ticket t) {
        Ticket existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(t.getTitle() != null ? t.getTitle() : existing.getTitle());
            existing.setBody(t.getBody() != null ? t.getBody() : existing.getBody());
            existing.setStatus(t.getStatus() != null ? t.getStatus() : existing.getStatus());
            existing.setRemarks(t.getRemarks() != null ? t.getRemarks() : existing.getRemarks());
            existing.setUpdatedDate(LocalDateTime.now());
            existing.setUpdatedBy(t.getUpdatedBy());
            return repo.save(existing);
        }
        return null;
    }

    @PutMapping("/{ticketId}/assign/{employeeId}")  // ← ADD THIS
    public Ticket assignToEmployee(@PathVariable Long ticketId, @PathVariable Long employeeId) {
        Ticket ticket = repo.findById(ticketId).orElse(null);
        Employee emp = empRepo.findById(employeeId).orElse(null);
        if (ticket != null && emp != null) {
            ticket.setAssignee(emp);
            ticket.setUpdatedDate(LocalDateTime.now());
            return repo.save(ticket);
        }
        return null;
    }

    @PutMapping("/{id}/remark")  // ← ADD THIS
    public Ticket addRemark(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Ticket ticket = repo.findById(id).orElse(null);
        if (ticket != null) {
            ticket.setRemarks(body.get("remark"));
            ticket.setStatus(body.get("status"));
            ticket.setUpdatedDate(LocalDateTime.now());
            ticket.setUpdatedBy(body.get("updatedBy"));
            return repo.save(ticket);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }

}
