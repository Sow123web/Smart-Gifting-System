package com.smartgift.controller;

import com.smartgift.dto.GiftRequest;
import com.smartgift.dto.GiftResponse;
import com.smartgift.service.GiftService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gifts")
@RequiredArgsConstructor
public class GiftController {

    private final GiftService giftService;

    // Create Gift (ADMIN)
    @PostMapping
    public ResponseEntity<GiftResponse> createGift(
            @Valid @RequestBody GiftRequest request) {

        return new ResponseEntity<>(
                giftService.createGift(request),
                HttpStatus.CREATED);
    }

    // Get All Gifts
    @GetMapping
    public ResponseEntity<List<GiftResponse>> getAllGifts() {

        return ResponseEntity.ok(giftService.getAllGifts());
    }

    // Get Gift By Id
    @GetMapping("/{id}")
    public ResponseEntity<GiftResponse> getGiftById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                giftService.getGiftById(id));
    }

    // Get Gifts By Category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<GiftResponse>> getByCategory(
            @PathVariable String category) {

        return ResponseEntity.ok(
                giftService.getGiftsByCategory(category));
    }

    // Search Gifts
    @GetMapping("/search")
    public ResponseEntity<List<GiftResponse>> searchGift(
            @RequestParam String keyword) {

        return ResponseEntity.ok(
                giftService.searchGifts(keyword));
    }

    // Update Gift
    @PutMapping("/{id}")
    public ResponseEntity<GiftResponse> updateGift(
            @PathVariable Long id,
            @Valid @RequestBody GiftRequest request) {

        return ResponseEntity.ok(
                giftService.updateGift(id, request));
    }

    // Delete Gift
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGift(
            @PathVariable Long id) {

        giftService.deleteGift(id);

        return ResponseEntity.ok("Gift deleted successfully.");
    }
}