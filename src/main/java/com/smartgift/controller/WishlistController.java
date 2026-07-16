package com.smartgift.controller;

import com.smartgift.dto.WishlistResponse;
import com.smartgift.service.WishlistService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    // Add gift to wishlist
    @PostMapping("/{giftId}")
    public ResponseEntity<WishlistResponse> addToWishlist(
            @PathVariable Long giftId) {

        WishlistResponse response = wishlistService.addToWishlist(giftId);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // View wishlist
    @GetMapping
    public ResponseEntity<List<WishlistResponse>> getWishlist() {

        return ResponseEntity.ok(wishlistService.getWishlist());
    }

    // Remove a gift from wishlist
    @DeleteMapping("/{giftId}")
    public ResponseEntity<String> removeFromWishlist(
            @PathVariable Long giftId) {

        wishlistService.removeFromWishlist(giftId);

        return ResponseEntity.ok("Gift removed from wishlist successfully.");
    }

    // Clear wishlist
    @DeleteMapping
    public ResponseEntity<String> clearWishlist() {

        wishlistService.clearWishlist();

        return ResponseEntity.ok("Wishlist cleared successfully.");
    }
}