package com.example.auction.dto;

import com.example.auction.entity.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AuctionResponse(Long id, String title, String description,
    BigDecimal startingPrice, BigDecimal currentPrice, LocalDateTime startTime,
    LocalDateTime endTime, AuctionStatus status, Long sellerUserId, Long winnerUserId) {
    public static AuctionResponse from(Auction a) {
        return new AuctionResponse(a.getId(), a.getTitle(), a.getDescription(),
            a.getStartingPrice(), a.getCurrentPrice(), a.getStartTime(),
            a.getEndTime(), a.getStatus(), a.getSellerUserId(), a.getWinnerUserId());
    }
}
