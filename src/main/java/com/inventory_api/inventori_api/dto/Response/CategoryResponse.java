package com.inventory_api.inventori_api.dto.Response;

import java.time.Instant;

public record CategoryResponse(
    Long id,
    String name,
    String description,
    boolean active,
    Instant createdAt

) {}