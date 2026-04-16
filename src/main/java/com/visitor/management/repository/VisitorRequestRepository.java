package com.visitor.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.visitor.management.entity.VisitorRequest;

public interface VisitorRequestRepository extends JpaRepository<VisitorRequest, Long> {
}