package com.example.mailing_service.controller;

import com.example.mailing_service.dto.SubscriberRequestDto;
import com.example.mailing_service.dto.SubscriberResponseDto;
import com.example.mailing_service.service.SubscriberService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/subscribers")
public class SubscriberController {

    private final SubscriberService subscriberService;

    public SubscriberController(SubscriberService subscriberService){
        this.subscriberService = subscriberService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SubscriberResponseDto createSubscriber(@RequestBody SubscriberRequestDto requestDto) {
        return subscriberService.createSubscriber(requestDto);
    }

    @GetMapping
    public List<SubscriberResponseDto> getAllSubscribers(){
        return subscriberService.getAllSubscribers();
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteSubscriber(@PathVariable Long id){
        subscriberService.deleteSubscriber(id);
        return Map.of("message", "구독자가 삭제되었습니다.");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleillegalArgumentException(IllegalArgumentException e){
        return Map.of("error", e.getMessage());
    }

}