package com.example.auction.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "auctions")
public class Auction {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false) private String title;
    @Column(length = 2000) private String description;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal startingPrice;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal currentPrice;
    @Column(nullable = false) private LocalDateTime startTime;
    @Column(nullable = false) private LocalDateTime endTime;
    @Enumerated(EnumType.STRING) @Column(nullable = false) private AuctionStatus status;
    private Long winnerUserId;
    @Column(nullable = false) private Long sellerUserId;

    protected Auction() {}
    public Auction(String title, String description, BigDecimal startingPrice,
                   LocalDateTime startTime, LocalDateTime endTime, Long sellerUserId) {
        this.title = title; this.description = description;
        this.startingPrice = startingPrice; this.currentPrice = startingPrice;
        this.startTime = startTime; this.endTime = endTime;
        this.sellerUserId = sellerUserId; this.status = AuctionStatus.ACTIVE;
    }
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public BigDecimal getStartingPrice() { return startingPrice; }
    public BigDecimal getCurrentPrice() { return currentPrice; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public AuctionStatus getStatus() { return status; }
    public Long getWinnerUserId() { return winnerUserId; }
    public Long getSellerUserId() { return sellerUserId; }
    public void setCurrentPrice(BigDecimal value) { currentPrice = value; }
    public void setWinnerUserId(Long value) { winnerUserId = value; }
    public void setStatus(AuctionStatus value) { status = value; }
}
