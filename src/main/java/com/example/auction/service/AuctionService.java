package com.example.auction.service;

import com.example.auction.dto.*;
import com.example.auction.entity.*;
import com.example.auction.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AuctionService {
    private final AuctionRepository auctions;
    private final BidRepository bids;

    public AuctionService(AuctionRepository auctions, BidRepository bids) {
        this.auctions = auctions; this.bids = bids;
    }

    @Transactional
    public AuctionResponse create(CreateAuctionRequest r) {
        if (!r.endTime().isAfter(r.startTime()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time must be after start time");
        Auction a = new Auction(r.title(), r.description(), r.startingPrice(),
            r.startTime(), r.endTime(), r.sellerUserId());
        return AuctionResponse.from(auctions.save(a));
    }

    @Transactional(readOnly = true)
    public List<AuctionResponse> all() {
        return auctions.findAll().stream().map(AuctionResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AuctionResponse get(Long id) { return AuctionResponse.from(getAuction(id)); }

    @Transactional
    public BidResponse placeBid(Long id, PlaceBidRequest r) {
        Auction a = auctions.findByIdForUpdate(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Auction not found"));
        LocalDateTime now = LocalDateTime.now();
        if (a.getStatus() != AuctionStatus.ACTIVE || now.isBefore(a.getStartTime()) || !now.isBefore(a.getEndTime()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Auction is not currently open");
        if (r.bidderUserId().equals(a.getSellerUserId()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Seller cannot bid on own auction");
        if (r.amount().compareTo(a.getCurrentPrice()) <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Bid must be greater than current price");
        a.setCurrentPrice(r.amount());
        return BidResponse.from(bids.save(new Bid(a, r.bidderUserId(), r.amount())));
    }

    @Transactional(readOnly = true)
    public List<BidResponse> history(Long id) {
        getAuction(id);
        return bids.findByAuctionIdOrderByBidTimeDesc(id).stream().map(BidResponse::from).toList();
    }

    @Transactional
    public AuctionResponse close(Long id) {
        Auction a = auctions.findByIdForUpdate(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Auction not found"));
        if (a.getStatus() == AuctionStatus.CLOSED) return AuctionResponse.from(a);
        if (LocalDateTime.now().isBefore(a.getEndTime()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Auction end time has not been reached");
        a.setStatus(AuctionStatus.CLOSED);
        bids.findByAuctionIdOrderByBidTimeDesc(id).stream().findFirst()
            .ifPresent(b -> a.setWinnerUserId(b.getBidderUserId()));
        return AuctionResponse.from(a);
    }

    private Auction getAuction(Long id) {
        return auctions.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Auction not found"));
    }
}
