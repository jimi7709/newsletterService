package com.example.mailing_service.dto;

public class ContentRequestDto {

    private String title;
    private String body;
    private String imageUrl;

    public ContentRequestDto(){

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
        this.title =title;
    }

    public void setBody(String body){
        this.body = body;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }


}