package com.example.mailing_service.controller;

import com.example.mailing_service.dto.MailRequestRequestDto;
import com.example.mailing_service.dto.MailRequestResponseDto;
import com.example.mailing_service.dto.MailPreviewResponseDto;
import com.example.mailing_service.dto.SendMailResult;
import com.example.mailing_service.service.MailRequestService;
import com.example.mailing_service.service.MailSendService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mail-requests")
public class MailRequestController {

    private final MailRequestService mailRequestService;
    private final MailSendService mailSendService;

    public MailRequestController(MailRequestService mailRequestService, MailSendService mailSendService){
        this.mailRequestService = mailRequestService;
        this.mailSendService = mailSendService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MailRequestResponseDto createMailRequest(@RequestBody MailRequestRequestDto requestDto){
        return mailRequestService.createMailRequest(requestDto);
    }

    @GetMapping
    public List<MailRequestResponseDto> getAllMailRequests(){
        return mailRequestService.getAllMailRequest();
    }

    @GetMapping("/{id}/preview")
    public MailPreviewResponseDto previewMail(@PathVariable Long id){
        return mailRequestService.previewMail(id);
    }

    @PostMapping("/{id}/send")
    public SendMailResult sendMail(@PathVariable Long id){
        return mailSendService.sendMailRequest(id);
    }


    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalArgumentException(IllegalArgumentException e){
        return Map.of("error", e.getMessage());
    }
}