# Shipping-Estimator-Pro

A full-stack web application designed to calculate complex shipping logistics for a B2B E-Commerce Marketplace connecting Kirana store owners with sellers across the country.

This system dynamically estimates shipping costs based on distance, transport mode, product weight, and preferred delivery speed. It automatically routes sellers to the nearest available marketplace warehouse using geospatial distance calculations.

## ✨ Features

- **Smart Routing**: Uses the Haversine formula to instantly pinpoint the nearest drop-off warehouse for a seller based on latitude/longitude coordinates.
- **Dynamic Pricing Engine**: Implements the **Strategy Design Pattern** to automatically select the most cost-effective transport mode based on distance:
  - Mini Van (0 - 100km): ₹3 / km / kg
  - Truck (100 - 500km): ₹2 / km / kg
  - Aeroplane (500km+): ₹1 / km / kg
- **Flexible Delivery Speeds**: Options for Standard and Express delivery with specialized weight surcharges.
- **Performance Optimized**: Built-in Spring Boot caching (`@Cacheable`) for intensive coordinate and distance lookup queries.
- **Beautiful UI**: A modern, responsive React Dashboard customized with "Glassmorphic" Tailwind components tailored for a professional B2B experience.

## 🛠️ Technology Stack

- **Backend**: Java 17, Spring Boot 3, Spring Data JPA, Hibernate
- **Database**: H2 (In-Memory Database, pre-populated with assignment test data)
- **Frontend**: React 18, Vite, Tailwind CSS, Lucide Icons
- **API Documentation**: SpringDoc OpenAPI (Swagger UI)

## 🚀 Getting Started

You can run both the frontend and backend locally to test the unified interface.

### 1. Start the Spring Boot Backend
The backend runs on port `8080`.

**If you have Maven installed:**
```bash
cd backend
mvn spring-boot:run
```

**If you DO NOT have Maven installed (Windows PowerShell):**
```powershell
cd backend
Invoke-WebRequest -Uri "https://archive.apache.org/dist/maven/maven-3/3.9.6/binaries/apache-maven-3.9.6-bin.zip" -OutFile "maven.zip"; Expand-Archive "maven.zip" -DestinationPath "." -Force; .\apache-maven-3.9.6\bin\mvn.cmd spring-boot:run
```

Once running, you can view the fully documented interactive API spec at:
👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

### 2. Start the React Frontend
The frontend dashboard runs on Vite's development server.

```bash
cd frontend
npm install
npm run dev
```

Open your browser to the local URL provided by Vite (typically 👉 **[http://localhost:5173](http://localhost:5173)**).

## 📡 API Endpoints

The system exposes the following REST APIs adhering to the assignment requirements:

- `GET /api/v1/warehouse/nearest?sellerId={id}&productId={id}`
  - Determines the closest warehouse for the seller.
- `GET /api/v1/shipping-charge?warehouseId={id}&customerId={id}&productId={id}&deliverySpeed={speed}`
  - Calculates the point-to-point transit cost from a known warehouse to the customer.
- `POST /api/v1/shipping-charge/calculate`
  - A composed orchestrator endpoint that automatically finds the nearest warehouse, routes the product, assigns the transport strategy, applies speed modifiers, and returns the final cost breakdown.

## 🧪 Testing

The Backend includes a comprehensive JUnit test suite utilizing Mockito to independently verify distance formulas, the Transport Strategy Factory, and the Shipping calculations.

To run the test suite:
```bash
cd backend
mvn test
```
