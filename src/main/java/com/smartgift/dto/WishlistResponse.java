package com.smartgift.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WishlistResponse {

    private Long wishlistId;

    private Long giftId;

    private String giftName;

    private String description;

    private Double price;

    private String category;

    private String imageUrl;

    private LocalDateTime addedAt;
}