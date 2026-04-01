package com.example.mailing_service.repository;

import com.example.mailing_service.entity.MailRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MailRequestRepository extends JpaRepository<MailRequest, Long> {
    
}