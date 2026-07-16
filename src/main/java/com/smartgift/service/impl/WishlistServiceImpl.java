package com.smartgift.service.impl;

import com.smartgift.dto.WishlistResponse;
import com.smartgift.entity.Gift;
import com.smartgift.entity.User;
import com.smartgift.entity.Wishlist;
import com.smartgift.exception.ResourceNotFoundException;
import com.smartgift.repository.GiftRepository;
import com.smartgift.repository.UserRepository;
import com.smartgift.repository.WishlistRepository;
import com.smartgift.service.WishlistService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final GiftRepository giftRepository;
    private final UserRepository userRepository;

    @Override
    public WishlistResponse addToWishlist(Long giftId) {

        User user = getLoggedInUser();

        Gift gift = giftRepository.findById(giftId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Gift not found"));

        wishlistRepository.findByUserAndGift(user, gift)
                .ifPresent(wishlist -> {
                    throw new IllegalArgumentException(
                            "Gift already exists in wishlist");
                });

        Wishlist wishlist = Wishlist.builder()
                .user(user)
                .gift(gift)
                .addedAt(LocalDateTime.now())
                .build();

        Wishlist savedWishlist = wishlistRepository.save(wishlist);

        return mapToResponse(savedWishlist);
    }

    @Override
    public List<WishlistResponse> getWishlist() {

        User user = getLoggedInUser();

        return wishlistRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void removeFromWishlist(Long giftId) {

        User user = getLoggedInUser();

        Gift gift = giftRepository.findById(giftId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Gift not found"));

        Wishlist wishlist = wishlistRepository
                .findByUserAndGift(user, gift)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Gift not found in wishlist"));

        wishlistRepository.delete(wishlist);
    }

    @Override
    public void clearWishlist() {

        User user = getLoggedInUser();

        wishlistRepository.deleteByUser(user);
    }

    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    private WishlistResponse mapToResponse(Wishlist wishlist) {

        Gift gift = wishlist.getGift();

        return WishlistResponse.builder()
                .wishlistId(wishlist.getId())
                .giftId(gift.getId())
                .giftName(gift.getName())
                .description(gift.getDescription())
                .price(gift.getPrice())
                .category(gift.getCategory())
                .imageUrl(gift.getImageUrl())
                .addedAt(wishlist.getAddedAt())
                .build();
    }
}