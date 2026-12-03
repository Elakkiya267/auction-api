package com.example.auction.dto;

import com.example.auction.entity.Bid;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BidResponse(Long id, Long bidderUserId, BigDecimal amount, LocalDateTime bidTime) {
    public static BidResponse from(Bid b) {
        return new BidResponse(b.getId(), b.getBidderUserId(), b.getAmount(), b.getBidTime());
    }
}
