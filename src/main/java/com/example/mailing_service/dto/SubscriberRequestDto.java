package com.example.mailing_service.dto;

public class SubscriberRequestDto {
    
    private String email;

    public SubscriberRequestDto(){

    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }
}
