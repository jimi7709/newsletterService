package com.example.mailing_service.dto;

public class MailRequestRequestDto {

    private String subject;
    private Long contentId;

    public MailRequestRequestDto(){

    }

    public String getSubject(){
        return subject;
    }

    public Long getContentId(){
        return contentId;
    }

    public void setsubject(String subject){
        this.subject = subject;
    }

    public void setBody(Long contentId){
        this.contentId = contentId;
    }

}