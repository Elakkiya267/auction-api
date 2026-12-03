package com.example.auction.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PlaceBidRequest(
    @NotNull @Positive Long bidderUserId,
    @NotNull @DecimalMin("0.01") BigDecimal amount
) {}
