# Yandex Taxi Scheduler

A Spring Boot microservice that periodically queries the Yandex Taxi API for ride prices between configured coordinates, stores them in PostgreSQL, and exposes metrics for monitoring with Prometheus and Grafana.

---

## Features

1. **Feign API Client**  
   - `TaxiApiClient` communicates with the Yandex Taxi API.  
   - Annotated with `@Timed` for collecting execution time metrics.  

2. **Scheduler**  
   - `YandexScheduler` runs every 30 seconds (`@Scheduled`) and requests current taxi prices.  
   - Prices are retrieved using start and finish coordinates from configuration.  

3. **Persistence**  
   - Prices are stored in PostgreSQL using `PriceRepository` (Spring Data JPA).  
   - Entity: `MomentPrice` with timestamp and price.  

4. **REST API**  
   - `PriceController` provides `/prices` endpoint to fetch all stored prices as JSON.  

5. **Configuration**  
   - Externalized properties for Yandex API (`clid`, `apiKey`) and coordinates.  
   - Uses `@ConfigurationProperties` for typed configuration.  

6. **Metrics & Monitoring**  
   - Micrometer with Prometheus registry.  
   - Custom timers and gauges (e.g., `gettingPriceFromYandexApi`, `schedulerTaxi`, `price_taxi`).  
   - Grafana dashboard can be used to visualize JVM, application, and custom metrics.  

---

## Technologies

- **Java 21**
- **Spring Boot 3**
- **Spring Data JPA + PostgreSQL**
- **Spring Cloud OpenFeign**
- **Micrometer + Prometheus**
- **Grafana**
- **Docker & Docker Compose**

---

## Build and Run
Build JAR with Maven
```bash mvn clean package -DskipTests```

### Run Locally
```bash java -jar target/YandexTaxiScheduler.jar```

### Run with Docker Compose
```bash docker-compose up --build```


### Services started:

PostgreSQL (port 5439)

YandexTaxiScheduler (port 8081)

Prometheus (port 9090)

Grafana 7.4.3 (port 3000, login: admin/admin)

### Endpoints

```bash GET /prices → Returns all collected prices```

```bash /actuator/prometheus → Exposes Prometheus metrics```

### Usage

Configure .env with CLID and APIKEY from Yandex Taxi API.

Start containers with Docker Compose.

Open Grafana at http://localhost:3000
.

Import a JVM/Micrometer dashboard JSON for monitoring.

[See screenshots](./screenshots)
