package com.example.mailing_service.entity;

import jakarta.persistence.*;

@Entity
public class MailRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;

    @ManyToOne
    @JoinColumn(name = "content_id")
    private Content content;
    private String status;

    public MailRequest(){

    }

    public MailRequest(String subject, Content  content, String status){
        this.subject = subject;
        this.content = content;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getSubject(){
        return subject;
    }

    public Content getContent(){
        return content;
    }

    public String getStatus(){
        return status;
    }

    public void setSubject(String subject){
        this.subject = subject;
    }

    public void setBody(Content content){
        this.content = content;
    }

    public void setStatus (String status){
        this.status = status;
    }
}