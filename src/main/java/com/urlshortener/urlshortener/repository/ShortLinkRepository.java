package com.urlshortener.urlshortener.repository;

import com.urlshortener.urlshortener.domain.ShortLink;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ShortLinkRepository extends JpaRepository<ShortLink, UUID> {
}
