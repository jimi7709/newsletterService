package com.example.mailing_service.dto;

public class SubscriberResponseDto {
    private Long id;
    private String email;

    public SubscriberResponseDto(Long id, String email){
        this.id = id;
        this.email = email;
    }

    public Long getId(){
        return id;
    }

    public String getEamil(){
        return email;
    }

}
