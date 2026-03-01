
# Simple Rate Limited API

## Overview
This project implements a simple API that returns a string response.  
The API includes a configurable rate limiting mechanism that restricts the number of requests a client can make within a 1-minute window.

## Features

- Simple API endpoint that returns a string response
- Rate limiting within a 1-minute time window
- Configurable per-client rate limits
- Supports different request limits for different clients

## Rate Limiting Requirements

The system should:

- Allow a fixed number of requests per client within a 1-minute window
- Reject requests exceeding the configured limit
- Support different limits for different clients

### Example Configuration

| Client | Allowed Requests per Minute |
|--------|----------------------------|
| A      | 5                          |
| B      | 10                         |

## Expected Behavior

- If Client A makes more than 5 requests within 1 minute, further requests should be rejected until the time window resets.
- If Client B makes more than 10 requests within 1 minute, further requests should be rejected until the time window resets.

## Future Enhancements

- Configurable time windows
- Distributed rate limiting (e.g., using Redis)
- Token bucket or sliding window implementation
- Monitoring and logging support