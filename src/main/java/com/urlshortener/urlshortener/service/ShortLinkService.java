package com.urlshortener.urlshortener.service;

import com.urlshortener.urlshortener.domain.ShortLink;
import com.urlshortener.urlshortener.dto.ShortLinkDto;
import com.urlshortener.urlshortener.mapper.ShortLinkMapper;
import com.urlshortener.urlshortener.repository.ShortLinkRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ShortLinkService {

  private final ShortLinkRepository repository;
  private final ShortLinkMapper mapper;

  // <SPEC_FORGE:SERVICE:ShortLink:GENERATED:V1:START>
  public Page<ShortLinkDto> findAll(Pageable pageable) {
    return repository.findAll(pageable).map(mapper::toDto);
    
  }

  public Optional<ShortLinkDto> findById(UUID id) {
    return repository.findById(id).map(mapper::toDto);
  }

  @Transactional
  public ShortLinkDto create(ShortLinkDto dto) {
    return mapper.toDto(repository.save(mapper.toEntity(dto)));
  }

  @Transactional
  public Optional<ShortLinkDto> update(UUID id, ShortLinkDto dto) {
    return repository.findById(id)
        .map(existing -> {
          mapper.toDto(existing); // merge fields here
          return mapper.toDto(repository.save(existing));
        });
  }

  @Transactional
  public boolean delete(UUID id) {
    if (!repository.existsById(id)) return false;
    repository.deleteById(id);
    return true;
  }
  // <SPEC_FORGE:SERVICE:ShortLink:GENERATED:V1:END>
}
