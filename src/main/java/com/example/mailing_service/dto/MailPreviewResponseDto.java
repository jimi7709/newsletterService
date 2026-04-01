package com.example.mailing_service.dto;

public class MailPreviewResponseDto {

    private String subject;
    private String html;

    public MailPreviewResponseDto(String subject, String html){
        this.subject = subject;
        this.html = html;
    }

    public String getSubject(){
        return subject;
    }

    public String getHtml(){
        return html;
    }
}