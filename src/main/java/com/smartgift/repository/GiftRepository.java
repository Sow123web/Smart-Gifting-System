package com.smartgift.repository;

import com.smartgift.entity.Gift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GiftRepository extends JpaRepository<Gift, Long> {

    List<Gift> findByCategory(String category);

    List<Gift> findByNameContainingIgnoreCase(String name);

}