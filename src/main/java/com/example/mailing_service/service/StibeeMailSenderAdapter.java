package com.example.mailing_service.service;

import com.example.mailing_service.dto.SendMailCommand;
import com.example.mailing_service.dto.SendMailResult;
import org.springframework.stereotype.Component;

//실제 스티비 API 호출 대신, 스티비 연동 자리에 들어갈 어댑터로 만들기.
//나중에 여기에 HTTP API 호출 코드를 넣으면 됨.
//나중에 MailgunSenderAdapater.로도 변경가능.

@Component
public class StibeeMailSenderAdapter implements MailSenderAdapter {

    @Override
    public SendMailResult send(SendMailCommand command){
        System.out.println("=== STIBEE SEND REQUEST ===");
        System.out.println("SUBJECT: " + command.getSubject());
        System.out.println("HTML: " + command.getHtml());
        
        return new SendMailResult(true, "스티비 발송 요청이 성공했다고 가정합니다.");
    }
}