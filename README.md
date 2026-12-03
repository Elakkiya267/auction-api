# Auction API (Java + Spring Boot)

A starter REST API for creating auctions, placing bids, viewing bid history and closing auctions.

## Requirements
- JDK 21
- Maven 3.9+ (or use the Maven wrapper if you add one)

## Run
```bash
mvn spring-boot:run
```
The API starts at `http://localhost:8080`. This starter uses an in-memory H2 database, so data resets when the app stops.

H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:auctiondb`
- Username: `sa`
- Password: leave blank

## Endpoints

| Method | URL | Purpose |
|---|---|---|
| POST | `/api/auctions` | Create an auction |
| GET | `/api/auctions` | List auctions |
| GET | `/api/auctions/{id}` | Get auction |
| POST | `/api/auctions/{id}/bids` | Place a bid |
| GET | `/api/auctions/{id}/bids` | Bid history |
| POST | `/api/auctions/{id}/close` | Close after end time |
| GET | `/api/auctions/{id}/winner` | Get winning user ID |

## Example: create auction
Use `POST http://localhost:8080/api/auctions` with JSON:
```json
{
  "title": "Wireless Headphones",
  "description": "Over-ear Bluetooth headphones",
  "startingPrice": 1000.00,
  "startTime": "2026-12-02T14:00:00",
  "endTime": "2026-12-02T16:00:00",
  "sellerUserId": 1
}
```

## Example: place a bid
Use `POST http://localhost:8080/api/auctions/1/bids`:
```json
{
  "bidderUserId": 2,
  "amount": 1200.00
}
```
A bid is accepted only while the auction is open, from someone other than the seller, and when its amount is greater than the current price.

## Important limitations
This is a learning/demo starter, not a production marketplace. User IDs are accepted directly in request bodies; there is no login, authentication, or authorization. Before production, add Spring Security/JWT, real user records, seller-only close permissions, payment handling, audit logging, rate limiting, and automated scheduled auction closing. Use a persistent database such as MySQL or PostgreSQL. Bid placement uses a pessimistic database lock to avoid accepting competing bids based on the same old price.
