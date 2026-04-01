package com.example.mailing_service.repository;

import com.example.mailing_service.entity.Content;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<Content, Long>{}