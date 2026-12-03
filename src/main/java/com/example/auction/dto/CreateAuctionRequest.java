package com.example.auction.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateAuctionRequest(
    @NotBlank String title,
    String description,
    @NotNull @DecimalMin("0.01") BigDecimal startingPrice,
    @NotNull LocalDateTime startTime,
    @NotNull LocalDateTime endTime,
    @NotNull @Positive Long sellerUserId
) {}
