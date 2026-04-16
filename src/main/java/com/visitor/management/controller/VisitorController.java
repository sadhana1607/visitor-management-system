package com.visitor.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.visitor.management.entity.VisitorRequest;
import com.visitor.management.service.VisitorService;

@RestController
@CrossOrigin
@RequestMapping("/api/visitor")
public class VisitorController {

    @Autowired
    private VisitorService service;

    @PostMapping("/create")
    public VisitorRequest create(@RequestBody VisitorRequest req) {
        return service.createRequest(req);
    }
}