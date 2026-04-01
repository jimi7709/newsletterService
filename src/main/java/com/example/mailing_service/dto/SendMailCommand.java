package com.example.mailing_service.dto;

//외부 플랫폼에 넘길 발송 데이터 묶음.
public class SendMailCommand {
    private String subject;
    private String html;

    public SendMailCommand(String subject, String html){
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