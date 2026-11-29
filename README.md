# customer-service

Customers microservice of the fintech ecosystem (TP Final). Persists in MySQL,
registers in Eureka, and calls `product-service` via **Feign** for the
aggregation endpoint `GET /customers/{id}/products`. Port: **8081**.

Full documentation — architecture, prerequisites, boot order, endpoints:

**https://github.com/NicolasZarateLobo/fintech-config-repo#readme**

## Quick start

Start order: config-server → eureka-server → product-service → **this service**.

Requires the `DB_PASSWORD` environment variable (your MySQL root password):

```powershell
$env:DB_PASSWORD = "your MySQL root password"
mvn spring-boot:run
```

Verify: `http://localhost:8081/customers/1/products` (via Feign) and Swagger UI
at `http://localhost:8081/swagger-ui/index.html`.
