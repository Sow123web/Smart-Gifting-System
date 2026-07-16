package com.smartgift.service;

import com.smartgift.dto.WishlistResponse;

import java.util.List;

public interface WishlistService {

    // Add a gift to the logged-in user's wishlist
    WishlistResponse addToWishlist(Long giftId);

    // Get the logged-in user's wishlist
    List<WishlistResponse> getWishlist();

    // Remove a specific gift from the wishlist
    void removeFromWishlist(Long giftId);

    // Clear the entire wishlist
    void clearWishlist();
}