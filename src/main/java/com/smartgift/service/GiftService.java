package com.smartgift.service;

import com.smartgift.dto.GiftRequest;
import com.smartgift.dto.GiftResponse;

import java.util.List;

public interface GiftService {

    GiftResponse createGift(GiftRequest request);

    List<GiftResponse> getAllGifts();

    GiftResponse getGiftById(Long id);

    List<GiftResponse> getGiftsByCategory(String category);

    List<GiftResponse> searchGifts(String keyword);

    GiftResponse updateGift(Long id, GiftRequest request);

    void deleteGift(Long id);
}