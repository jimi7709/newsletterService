package com.example.mailing_service.entity;

import jakarta.persistence.*;


@Entity
public class Content {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 10000)
    private String body;

    private String imageUrl; 

    public Content(){

    }

    public Content(String title, String body, String imageUrl){
        this.title =title;
        this.body =body;
        this.imageUrl = imageUrl;
    }

    public Long getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getBody(){
        return body;
    }
    public String getImageUrl(){
        return imageUrl;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setBody(String body){
        this.body = body;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }
}


