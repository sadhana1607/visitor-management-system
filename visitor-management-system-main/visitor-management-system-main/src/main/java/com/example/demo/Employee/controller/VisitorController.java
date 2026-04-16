package com.example.demo.Employee.controller;

import com.example.demo.Employee.entity.VisitorRequest;
import com.example.demo.Employee.service.VisitorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/visitor")
@CrossOrigin("*")
public class VisitorController {

    private final VisitorService service;

    public VisitorController(VisitorService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping("/create/{employeeId}/{organizationId}")
    public VisitorRequest create(
            @PathVariable Long employeeId,
            @PathVariable Long organizationId,
            @RequestBody VisitorRequest req) {
        return service.createRequest(employeeId, organizationId, req);
    }

    // GET ALL
    @GetMapping("/all")
    public List<VisitorRequest> getAll() {
        return service.getAllVisitors();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public VisitorRequest getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public VisitorRequest update(
            @PathVariable Long id,
            @RequestBody VisitorRequest req) {
        return service.update(id, req);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted Successfully";
    }
}