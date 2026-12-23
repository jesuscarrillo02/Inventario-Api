package com.inventory_api.inventori_api.dto.request;

import jakarta.validation.constraints.NotNull;

public record CategoryStatusRequest(
     @NotNull
    boolean active
) {}
