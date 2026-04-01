package com.example.mailing_service.controller;

import com.example.mailing_service.dto.ContentRequestDto;
import com.example.mailing_service.dto.ContentResponseDto;
import com.example.mailing_service.service.ContentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contents")
public class ContentController{

    private final ContentService contentService;

    public ContentController(ContentService contentService){
        this.contentService = contentService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContentResponseDto createContent(@RequestBody ContentRequestDto requestDto){
        return contentService.createContent(requestDto);
    }

    @GetMapping
    public List<ContentResponseDto> getAllContents(){
        return contentService.getAllContents();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalArgumentException(IllegalArgumentException e){
        return Map.of("error",e.getMessage());
    }

}
