package com.urlshortener.urlshortener.mapper;

import com.urlshortener.urlshortener.domain.ShortLink;
import com.urlshortener.urlshortener.dto.ShortLinkDto;

import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ShortLinkMapper {

  ShortLinkDto toDto(ShortLink entity);

  @Mapping(target = "id", ignore = true)
  @Mapping(target = "createdAt", ignore = true)
  @Mapping(target = "updatedAt", ignore = true)
  ShortLink toEntity(ShortLinkDto dto);
}
