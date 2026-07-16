package com.smartgift.repository;

import com.smartgift.entity.Gift;
import com.smartgift.entity.User;
import com.smartgift.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    // Get all wishlist items of a user
    List<Wishlist> findByUser(User user);

    // Check if a gift already exists in the user's wishlist
    Optional<Wishlist> findByUserAndGift(User user, Gift gift);

    // Remove a specific gift from the user's wishlist
    void deleteByUserAndGift(User user, Gift gift);

    // Remove all wishlist items of a user
    void deleteByUser(User user);
}