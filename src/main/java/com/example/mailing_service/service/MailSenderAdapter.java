package com.example.mailing_service.service;

import com.example.mailing_service.dto.SendMailCommand;
import com.example.mailing_service.dto.SendMailResult;

// 핵심 인터페이스(외부 플랫폼 연결)
public interface MailSenderAdapter {
    SendMailResult send(SendMailCommand command);
}