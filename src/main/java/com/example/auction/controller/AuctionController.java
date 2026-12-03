package com.example.auction.controller;

import com.example.auction.dto.*;
import com.example.auction.service.AuctionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/auctions")
public class AuctionController {
    private final AuctionService service;
    public AuctionController(AuctionService service) { this.service = service; }

    @PostMapping
    public AuctionResponse create(@Valid @RequestBody CreateAuctionRequest request) {
        return service.create(request);
    }
    @GetMapping
    public List<AuctionResponse> all() { return service.all(); }
    @GetMapping("/{id}")
    public AuctionResponse get(@PathVariable Long id) { return service.get(id); }
    @PostMapping("/{id}/bids")
    public BidResponse bid(@PathVariable Long id, @Valid @RequestBody PlaceBidRequest request) {
        return service.placeBid(id, request);
    }
    @GetMapping("/{id}/bids")
    public List<BidResponse> history(@PathVariable Long id) { return service.history(id); }
    @PostMapping("/{id}/close")
    public AuctionResponse close(@PathVariable Long id) { return service.close(id); }
    @GetMapping("/{id}/winner")
    public Long winner(@PathVariable Long id) { return service.get(id).winnerUserId(); }
}
