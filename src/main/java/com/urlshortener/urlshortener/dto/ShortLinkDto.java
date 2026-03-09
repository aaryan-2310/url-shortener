package com.urlshortener.urlshortener.dto;

import java.time.LocalDate;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShortLinkDto {

  private java.util.UUID id;
  private Integer clickCount;
  private String description;
  private LocalDate expirationDate;
  private String originalUrl;
  private String shortCode;
  private String title;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}
