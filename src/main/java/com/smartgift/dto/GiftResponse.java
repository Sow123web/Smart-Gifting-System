package com.smartgift.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GiftResponse {

    private Long id;

    private String name;

    private String description;

    private Double price;

    private String category;

    private String imageUrl;

    private String createdBy;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}