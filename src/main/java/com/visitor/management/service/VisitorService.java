package com.visitor.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.visitor.management.entity.VisitorRequest;
import com.visitor.management.repository.VisitorRequestRepository;

import java.util.UUID;

@Service
public class VisitorService {

    @Autowired
    private VisitorRequestRepository repo;

    public VisitorRequest createRequest(VisitorRequest req) {
        req.setPassCode(UUID.randomUUID().toString());
        return repo.save(req);
    }
}