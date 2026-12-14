# StockFlow — CPAN-228 Deliverable 3

StockFlow extends the existing catalogue and warehouse application with an independent replenishment service. The primary app owns products, physical stock and users; the service owns replenishment request snapshots and calculations. Completing a request does not change physical stock.

## Run locally
Java 21 and Maven required. Start two terminals in this directory.

Terminal 1: `cd inventory-service` then `mvn clean test` and `mvn spring-boot:run` (8081).

Terminal 2: `cd primary-app`, then `mvn clean test` and `mvn spring-boot:run` (8080). Configure staff/admin environment variables as described in primary-app/README.md before first launch. Visit http://localhost:8080, sign in as STAFF or ADMIN and open Replenishment.

## Architecture
Primary app (8080, H2 stockflow database) uses RestTemplate HTTP/JSON with connection/read timeouts to inventory-service (8081, independent H2 replenishment database). The service binds to loopback for classroom use; it is not a public authenticated API. Service failures display warnings and do not stop catalogue operations.

API base: http://localhost:8081/api/replenishments
- GET / and /{id}: list and retrieve requests
- POST /: create (JSON: {"sku":"ELEC-CH65","warehouse":"Toronto Distribution Hub","quantity":8,"reorderLevel":12})
- PUT /{id}: replace snapshot using same JSON
- PUT /{id}/complete: mark completed
- DELETE /{id}: remove request
- GET /summary: aggregate total/open/completed requests, shortage and recommended units for open requests

Shortage = max(0, threshold - stock). When stock is at or below threshold, recommended replenishment targets twice the threshold; otherwise zero. Startup creates sample requests when empty. Requests are planning snapshots and may be repeated; no automatic physical stock change.

## Demo checklist
1. Verify old product search, filtering, sorting, paging and login/roles.
2. Sign in as staff/admin and open Replenishment. Create a request from a stock row. Verify live summary changes and complete/delete a test request.
3. Open API summary in browser. Exercise CRUD with an API client.
4. Stop service; reload dashboard and verify warning and regular app still works. Restart service.
5. Verify viewer cannot access replenishment or POST products.
6. Run tests for both projects. Record short demo and submit GitHub link; optional presentation follows instructor rubric.

## Contributions
Document actual work by each team member before submission. Do not claim unverified contributions. Instructor feedback has not been provided; review it before submission.
