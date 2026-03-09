package com.urlshortener.urlshortener.domain;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "short_links")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShortLink implements Serializable {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  @Column(name = "id", updatable = false, nullable = false)
  private java.util.UUID id;

  // <SPEC_FORGE:ENTITY:ShortLink:GENERATED:V1:START>
  @Column(name = "click_count")
  private Integer clickCount;

  @Column(name = "description")
  private String description;

  @Column(name = "expiration_date")
  private LocalDate expirationDate;

  @Column(name = "original_url", nullable = false)
  private String originalUrl;

  @Column(name = "short_code", nullable = false, unique = true)
  private String shortCode;

  @Column(name = "title")
  private String title;

  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  private LocalDateTime updatedAt;
  // <SPEC_FORGE:ENTITY:ShortLink:GENERATED:V1:END>
}
