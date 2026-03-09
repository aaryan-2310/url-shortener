package com.urlshortener.urlshortener.controller;

import com.urlshortener.urlshortener.dto.ShortLinkDto;
import com.urlshortener.urlshortener.service.ShortLinkService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/short-links")
@RequiredArgsConstructor
@Tag(name = "ShortLink", description = "ShortLink CRUD operations")
public class ShortLinkController {

  private final ShortLinkService service;

  // <SPEC_FORGE:CONTROLLER:ShortLink:GENERATED:V1:START>
  @GetMapping
  @Operation(summary = "List all ShortLink records")
  public Page<ShortLinkDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find ShortLink by ID")
  public ResponseEntity<ShortLinkDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new ShortLink")
  public ResponseEntity<ShortLinkDto> create(@RequestBody ShortLinkDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/short-links/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update ShortLink by ID")
  public ResponseEntity<ShortLinkDto> update(
      @PathVariable UUID id, @RequestBody ShortLinkDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete ShortLink by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
  // <SPEC_FORGE:CONTROLLER:ShortLink:GENERATED:V1:END>
}
