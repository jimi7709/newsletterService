package com.example.mailing_service.dto;

public class ContentResponseDto {
    private Long id;
    private String title;
    private String body;
    private String imageUrl;

    public ContentResponseDto(Long id, String title, String body, String imageUrl){
        this.id = id;
        this.title = title;
        this.body= body;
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
}