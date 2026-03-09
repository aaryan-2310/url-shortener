package com.urlshortener.urlshortener.service;

import com.urlshortener.urlshortener.domain.ShortLink;
import com.urlshortener.urlshortener.dto.ShortLinkDto;
import com.urlshortener.urlshortener.mapper.ShortLinkMapper;
import com.urlshortener.urlshortener.repository.ShortLinkRepository;
import com.urlshortener.urlshortener.service.ShortLinkService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ShortLinkServiceTest {

  @Mock private ShortLinkRepository repository;
  @Mock private ShortLinkMapper mapper;
  @InjectMocks private ShortLinkService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new ShortLink();
    var dto = new ShortLinkDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}
