# Service Pulse dashboard

Responsive Spring Boot dashboard for quickly spotting service health issues.

## Run

Requires Java 17 and Maven. From the project root run `mvn spring-boot:run`, then open http://localhost:8080. Run tests with `mvn test`.

## Features

- Date and service filters; API at `/api/usage` and aggregate endpoint `/api/summary`.
- Request/error daily trend, requests, error rate, average p95 latency, and cost KPIs.
- Per service alert when error rate exceeds 1% or average p95 exceeds 500 ms.
- Flags the `Payments-API` source row for review while grouping its display under `payments-api`.

## Data assumptions and limitations

JSON is loaded from `src/main/resources/data/service-usage.json`. Exact duplicate date/service/region records are dropped. Service names are lowercased for grouping. Invalid dates and blank service names are skipped. Null or nonnumeric measures are treated as missing; missing latency is excluded from latency averages. Requests, errors, and cost totals treat missing measures as zero. The `Payments-API` case variant is flagged rather than merged semantically because it contains dramatically different metrics; aggregation still presents normalized names together, so inspect flagged rows before operational decisions. Data is an in-memory static snapshot and thresholds are fixed illustrative defaults.
