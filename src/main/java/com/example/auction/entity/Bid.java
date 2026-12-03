package com.example.auction.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bids")
public class Bid {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) private Auction auction;
    @Column(nullable = false) private Long bidderUserId;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal amount;
    @Column(nullable = false) private LocalDateTime bidTime;

    protected Bid() {}
    public Bid(Auction auction, Long bidderUserId, BigDecimal amount) {
        this.auction = auction; this.bidderUserId = bidderUserId;
        this.amount = amount; this.bidTime = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Long getBidderUserId() { return bidderUserId; }
    public BigDecimal getAmount() { return amount; }
    public LocalDateTime getBidTime() { return bidTime; }
}
