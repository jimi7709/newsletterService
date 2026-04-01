package com.example.mailing_service.service;
// 살재 발송 흐름 관리.(메일 요청 관리, HTML생성, 상태 변경, 발송 호출을 한 곳에서 관리.)

import com.example.mailing_service.dto.SendMailCommand;
import com.example.mailing_service.dto.SendMailResult;
import com.example.mailing_service.entity.MailRequest;
import com.example.mailing_service.repository.MailRequestRepository;
import org.springframework.stereotype.Service;


@Service
public class MailSendService {

    private final MailRequestRepository mailRequestRepository;
    private final MailContentBuilderService mailContentBuilderService;
    private final MailSenderAdapter mailSenderAdapter;

    public MailSendService(MailRequestRepository mailRequestRepository,
        MailContentBuilderService mailContentBuilderService,
        MailSenderAdapter mailSenderAdapter){
            this.mailRequestRepository = mailRequestRepository;
            this.mailContentBuilderService = mailContentBuilderService;
            this.mailSenderAdapter = mailSenderAdapter;
    }

    

    public SendMailResult sendMailRequest(Long mailRequestId){
        MailRequest mailRequest = mailRequestRepository.findById(mailRequestId)
            .orElseThrow(() -> new IllegalArgumentException("해당 메일 요청이 존재하지 않습니다."));

        String html = mailContentBuilderService.buildHtml(mailRequest.getContent());

        SendMailCommand command = new SendMailCommand(mailRequest.getSubject(), html);

        SendMailResult result = mailSenderAdapter.send(command);

        if(result.isSuccess()){//발송 상태 추적.
            mailRequest.setStatus("SENT");
        }
        else{
            mailRequest.setStatus("FAILED");
        }

        mailRequestRepository.save(mailRequest);

        return result;
    }
}