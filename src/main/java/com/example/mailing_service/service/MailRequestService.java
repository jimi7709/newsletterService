package com.example.mailing_service.service;

import com.example.mailing_service.dto.MailRequestRequestDto;
import com.example.mailing_service.dto.MailRequestResponseDto;
import com.example.mailing_service.dto.MailPreviewResponseDto;
import com.example.mailing_service.entity.Content;
import com.example.mailing_service.entity.MailRequest;
import com.example.mailing_service.repository.ContentRepository;
import com.example.mailing_service.repository.MailRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MailRequestService {

    private final ContentRepository contentRepository;
    private final MailRequestRepository mailRequestRepository;
    private final MailContentBuilderService mailContentBuilderService;
    

    public MailRequestService(MailRequestRepository mailRequestRepository, ContentRepository contentRepository,
        MailContentBuilderService mailContentBuilderService){
        this.mailRequestRepository = mailRequestRepository;
        this.contentRepository = contentRepository;
        this.mailContentBuilderService = mailContentBuilderService;
    }

    public MailRequestResponseDto createMailRequest(MailRequestRequestDto requestDto){
        String subject  = normalize(requestDto.getSubject());
        Long contentId = requestDto.getContentId();

        validate(subject, contentId);

        Content content = contentRepository.findById(contentId).orElseThrow(() -> new IllegalArgumentException("해당 콘텐츠가 존재하지 않습니다."));


        MailRequest mailRequest = new MailRequest(subject, content, "PENDING");
        MailRequest savedMailRequest = mailRequestRepository.save(mailRequest);

        return new MailRequestResponseDto(
            savedMailRequest.getId(),
             savedMailRequest.getSubject(),
             savedMailRequest.getContent().getId(),
             savedMailRequest.getContent().getTitle(),
             savedMailRequest.getStatus()
             );

    }

    public List<MailRequestResponseDto> getAllMailRequest(){
        return mailRequestRepository.findAll()
            .stream()
            .map(mailRequest -> new MailRequestResponseDto(
                mailRequest.getId(), mailRequest.getSubject(), mailRequest.getContent().getId(), mailRequest.getContent().getTitle(),
                 mailRequest.getStatus()
            ))
                .toList();
    }

    public MailPreviewResponseDto previewMail(Long mailRequestId){
        MailRequest mailRequest = mailRequestRepository.findById(mailRequestId)
            .orElseThrow(() -> new IllegalArgumentException("해당 메일 요청이 존재하지 않습니다."));

        String html = mailContentBuilderService.buildHtml(mailRequest.getContent());

        return new MailPreviewResponseDto(mailRequest.getSubject(), html);
    }




    private String normalize(String value){
        if (value == null){
            return null;
        }

        return value.trim();
    }

    private void validate(String subject, Long contentId){
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("제목은 필수입니다.");
        }

        if (contentId == null ){
            throw new IllegalArgumentException("contentId는 필수입니다.");
        }
    }


}