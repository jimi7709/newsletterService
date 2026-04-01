package com.example.mailing_service.service;

import com.example.mailing_service.dto.ContentRequestDto;
import com.example.mailing_service.dto.ContentResponseDto;
import com.example.mailing_service.entity.Content;
import com.example.mailing_service.repository.ContentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service 
public class ContentService {
    private final ContentRepository contentRepository;

    public ContentService(ContentRepository contentRepository){
        this.contentRepository = contentRepository;
    }

    public ContentResponseDto createContent(ContentRequestDto requestDto){
        String title = normalize(requestDto.getTitle());
        String body = normalize(requestDto.getBody());
        String imageUrl = normalize(requestDto.getImageUrl());

        validate(title, body);

        Content content = new Content(title, body,imageUrl);
        Content savedContent = contentRepository.save(content);

        return new ContentResponseDto(
            savedContent.getId(),
            savedContent.getTitle(),
            savedContent.getBody(),
            savedContent.getImageUrl()
        );
    }

    public List<ContentResponseDto> getAllContents(){
        return contentRepository.findAll()
            .stream()
            .map(content -> new ContentResponseDto(content.getId(), content.getTitle(), content.getBody(),content.getImageUrl()))
            .toList();
    }

    public ContentResponseDto getContentById(Long id){
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 콘텐츠가 존재하지 않습니다."));

        return new ContentResponseDto(
            content.getId(),
            content.getTitle(),
            content.getBody(),
            content.getImageUrl()
        );
        
    }

    private String normalize(String value){
        if (value == null){
            return null;
        }
        return value.trim();
    }

    private void validate(String title, String body){
        if (title == null || title.isBlank()){
            throw new IllegalArgumentException("제목은 필수입니다.");
        }

        if (body == null || body.isBlank()){
            throw new IllegalArgumentException("본문은 필수입니다.");
        }
    }

}