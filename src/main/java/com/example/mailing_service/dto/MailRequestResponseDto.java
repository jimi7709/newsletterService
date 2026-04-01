package com.example.mailing_service.dto;

public class MailRequestResponseDto {
    
    private Long id;
    private String subject;
    private Long contentId;
    private String contentTitle;
    private String status;

    public MailRequestResponseDto(Long id, String subject, Long contentId, String contentTitle, String status) {
        this.id = id;
        this.subject = subject;
        this.contentId = contentId;
        this.contentTitle = contentTitle;
        this.status = status;
    }

    public Long getId(){
        return id;
    }

    public String getSubject(){
        return subject;
    }

    public Long getContentId(){
        return contentId;
    }

    public String getContentTitle(){
        return contentTitle;
    }

    public String getStatus(){
        return status;
    }

}
