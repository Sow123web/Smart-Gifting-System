package com.smartgift.service.impl;

import com.smartgift.dto.GiftRequest;
import com.smartgift.dto.GiftResponse;
import com.smartgift.entity.Gift;
import com.smartgift.entity.User;
import com.smartgift.exception.ResourceNotFoundException;
import com.smartgift.repository.GiftRepository;
import com.smartgift.repository.UserRepository;
import com.smartgift.service.GiftService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GiftServiceImpl implements GiftService {

    private final GiftRepository giftRepository;
    private final UserRepository userRepository;

    @Override
    public GiftResponse createGift(GiftRequest request) {

        // Get logged-in user's email from JWT
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        // Find user from database
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // Create Gift
        Gift gift = Gift.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory())
                .imageUrl(request.getImageUrl())
                .createdBy(user)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Gift savedGift = giftRepository.save(gift);

        return mapToResponse(savedGift);
    }

    @Override
    public List<GiftResponse> getAllGifts() {

        return giftRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GiftResponse getGiftById(Long id) {

        Gift gift = giftRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Gift not found with id : " + id));

        return mapToResponse(gift);
    }

    @Override
    public List<GiftResponse> getGiftsByCategory(String category) {

        return giftRepository.findByCategory(category)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<GiftResponse> searchGifts(String keyword) {

        return giftRepository.findByNameContainingIgnoreCase(keyword)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GiftResponse updateGift(Long id, GiftRequest request) {

        Gift gift = giftRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Gift not found with id : " + id));

        gift.setName(request.getName());
        gift.setDescription(request.getDescription());
        gift.setPrice(request.getPrice());
        gift.setCategory(request.getCategory());
        gift.setImageUrl(request.getImageUrl());
        gift.setUpdatedAt(LocalDateTime.now());

        Gift updatedGift = giftRepository.save(gift);

        return mapToResponse(updatedGift);
    }

    @Override
    public void deleteGift(Long id) {

        Gift gift = giftRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Gift not found with id : " + id));

        giftRepository.delete(gift);
    }

    private GiftResponse mapToResponse(Gift gift) {

        return GiftResponse.builder()
                .id(gift.getId())
                .name(gift.getName())
                .description(gift.getDescription())
                .price(gift.getPrice())
                .category(gift.getCategory())
                .imageUrl(gift.getImageUrl())
                .createdBy(
                        gift.getCreatedBy() != null
                                ? gift.getCreatedBy().getFullName()
                                : null
                )
                .createdAt(gift.getCreatedAt())
                .updatedAt(gift.getUpdatedAt())
                .build();
    }
}