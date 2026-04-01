package com.example.mailing_service.dto;

//메일 발송 결과 표현
public class SendMailResult {
    private boolean success;
    private String message;

    public SendMailResult(boolean success, String message){
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess(){
        return success;

    }

    public String getMessage() {
        return message;
    }


}