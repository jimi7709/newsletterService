package com.example.mailing_service.service;

import com.example.mailing_service.dto.SubscriberRequestDto;
import com.example.mailing_service.dto.SubscriberResponseDto;
import com.example.mailing_service.entity.Subscriber;
import com.example.mailing_service.repository.SubscriberRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.regex.Pattern;

@Service
public class SubscriberService {

    private final SubscriberRepository subscriberRepository;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public SubscriberService(SubscriberRepository subscriberRepository){
        this.subscriberRepository = subscriberRepository;
    }

    public SubscriberResponseDto createSubscriber(SubscriberRequestDto requestDto){
        String email = normalizeEmail(requestDto.getEmail());

        validateEmail(email);

        if(subscriberRepository.existsByEmail(email)){
            throw new IllegalArgumentException("이미 등록된 이메일입니다.");
        }


        Subscriber subscriber = new Subscriber(email);
        Subscriber savedSubscriber = subscriberRepository.save(subscriber);

        return new SubscriberResponseDto(savedSubscriber.getId(), savedSubscriber.getEmail());

        
    }

    public List<SubscriberResponseDto> getAllSubscribers(){
        return subscriberRepository.findAll()
                .stream()
                .map(subscriber -> new SubscriberResponseDto(
                    subscriber.getId(), subscriber.getEmail()
                ))
                .toList();
    }

    public void deleteSubscriber(Long id){
        if (!subscriberRepository.existsById(id)){
            throw new IllegalArgumentException("해당 구독자가 존재하지 않습니다.");
        }

        subscriberRepository.deleteById(id);
    }

    private String normalizeEmail(String email){
        if (email == null){
            return null;
        }
        return email.trim().toLowerCase();
    }

    private void validateEmail(String email){
        if(email == null || email.isBlank()){
            throw new IllegalArgumentException("이메일은 필수입니다.");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()){
            throw new IllegalArgumentException("올바른 이메일 형식이 아닙니다.");
        }
    }


}