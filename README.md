# Inventory & Order Microservices System

This project consists of two Spring Boot microservices:

- **📦 Inventory Service** – Manages item stock levels
- **🛒 Order Service** – Handles placing and listing customer orders

The two services communicate over HTTP and validate business logic such as stock availability and item code correctness. Both services can be run separately or together using Docker Compose.

---

## 📁 Project Structure

inventory-order-microservices/  
├── inventory/ # Handles inventory operations  
├── order/ # Handles order creation and listing  
├── docker-compose.yml # Runs both services in containers  
└── README.md # Project documentation


---

## 🚀 How to Run the Project

### ✅ Prerequisites

- **Java 21**
- **Maven**
- **Docker & Docker Compose**
- (Optional) Postman or any REST client for testing

---

### ▶️ Run Services with Maven (Manually)

1. **Clone the repository:**
   
  `git clone https://github.com/youssefmahmoud10/Inventory-Order-Assessment.git`  
  `cd inventory-order-microservices`


2. Start Inventory Service:
   
  `cd inventory-service`  
  `mvn spring-boot:run`


3. Start Order Service (in a new terminal):

`cd order-service`  
`mvn spring-boot:run`


### 🐳 Run with Docker Compose (Recommended)

From the root of the project, run:  
`docker-compose up --build`

This will start both services in containers:

- Inventory Service → http://localhost:8081

- Order Service → http://localhost:8080




#### 🔌 API Endpoints
### 📦 Inventory Service – `http://localhost:8081`
`GET /inventory/items/{itemCode}`

Get the stock level of a specific item.

- ✅ Valid itemCode → returns current stock

- ❌ Invalid itemCode → returns error message

`POST /inventory/items/{itemCode}/decrease/{quantity}`

Decrease stock for an item if stock is available.

- itemCode must exist

- quantity must be greater than 0

- Cannot decrease more than what's in stock

- Returns detailed error messages if invalid

----

### 🛒 Order Service – `http://localhost:8080`  
`GET /orders/ls`

Returns a list of all orders placed.

`POST /orders/`

Create a new order.

Request body (JSON):

<pre> ```json { "itemCode": "item123", "quantity": 1 }``` </pre>

Validation rules:

- itemCode must exist in inventory

- quantity must be greater than 0

- Stock must be sufficient

If valid, the order is placed and stock is reduced in the inventory.

---

### 🧪 Testing the APIs

You can use Postman, cURL, or any REST API client.

Example: Create Order with cURL  
<pre> ```bash curl -X POST http://localhost:8082/orders/ \ -H "Content-Type: application/json" \ -d '{"itemCode": "item123", "quantity": 1}'``` </pre>

---


### ⚙️ Technologies Used

- Java 21

- Spring Boot 3

- Spring Web / Data JPA

- H2 In-Memory Database

- Lombok

- Maven

- Docker & Docker Compose  
  
- **Swagger / Springdoc OpenAPI** – for interactive API documentation


---

### ✅ Features

- Inventory validation and real-time stock tracking

- Order creation with stock check

- REST communication between microservices

- Field validation using annotations

- Custom exceptions with descriptive messages

- Docker Compose for simplified multi-service startup    

---

### 📌 Notes

- Inventory data is stored in memory (H2) and resets on service restart.

- Error handling ensures the client gets meaningful messages (e.g. item not found, invalid quantity, insufficient stock).

- The services are decoupled and only interact through RESTful endpoints.    

---

### 👨‍💻 Author

Youseef Mahmoud
GitHub: https://github.com/youssefmahmoud10






