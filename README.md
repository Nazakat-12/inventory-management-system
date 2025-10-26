Spring Boot Inventory Management System

Developed by: Nazakat Ali

This is a professional-grade REST API for a back-office Inventory Management System. It's built with Spring Boot, Spring Data JPA, and a clear layered architecture, making it an ideal portfolio project for a backend developer role.

This project focuses on the complex business logic, transactional integrity, and data modeling required for a real-world enterprise application.

Tech Stack

Java 17

Spring Boot 3

Spring Data JPA (Hibernate)

Spring Web

H2 In-Memory Database (for development)

Spring Validation (for DTOs)

Lombok

Maven

Core Concepts Demonstrated

Layered Architecture: (Controller -> Service -> Repository)

Data Transfer Objects (DTOs): Using records (ProductDTO, StockMovementRequest) to separate API contracts from database models.

Transactional Business Logic: Using @Transactional in the InventoryService to ensure stock movements are atomic (they either all succeed or all fail).

Complex Data Modeling: Using OneToMany and ManyToOne to model the relationships between Product, Supplier, Warehouse, and InventoryItem.

Custom Exception Handling: Professional, centralized error handling using @ControllerAdvice for business logic errors (InsufficientStockException) and data errors (ResourceNotFoundException).

How to Run

Clone this repository (or copy these files into a new project).

Make sure you have Java 17 and Maven installed.

Open the project in your favorite IDE (like IntelliJ IDEA or VSCode).

Run the main application InventoryManagementSystemApplication.java.

The server will start on http://localhost:8081.

How to Test (Proof it Works)

This is a backend API, so it is tested using an API client like Postman.

Database Console: You can view the live in-memory database at:
http://localhost:8081/h2-console

JDBC URL: jdbc:h2:mem:inventorydb

User Name: sa

Password: password

Postman Collection: (Coming Soon - You will add a link to your exported Postman file here)

Demo GIF: (Coming Soon - You'Â™ll add a GIF here showing you using Postman and the H2 console)

API Endpoints (Starter)

Inventory Logic

POST /api/v1/inventory/add: Adds stock for a product in a warehouse.

Body: StockMovementRequest

POST /api/v1/inventory/remove: Removes stock for a product in a warehouse.

Body: StockMovementRequest

GET /api/v1/inventory?productId=1&warehouseId=1: Get the current stock level for one item.

GET /api/v1/inventory/warehouse/1: Get all inventory items in a specific warehouse.

YOUR PROJECT ROADMAP (How to Impress Recruiters)

This starter project is the foundation. The goal is to add these features, making a new commit for each one.

Phase 1: Basic CRUD

[ ] Create a ProductService and ProductController.

[ ] Implement full CRUD (Create, Read, Update, Delete) endpoints for /api/v1/products.

[ ] Create a WarehouseService and WarehouseController.

[ ] Implement full CRUD endpoints for /api/v1/warehouses.

[ ] Create a SupplierService and SupplierController.

[ ] Implement full CRUD endpoints for /api/v1/suppliers.

Phase 2: Add Spring Security

[ ] Add the spring-boot-starter-security dependency.

[ ] Implement basic JWT (JSON Web Token) authentication.

[ ] Create POST /api/auth/register and POST /api/auth/login endpoints.

[ ] Secure all API endpoints (except auth) so they require a valid token.

Phase 3: Advanced Business Logic

[ ] (Impressive) Add a StockMovementLog entity. Every time stock is added or removed, create a new log entry (who, what, when, how many, from/to). This is crucial for auditing.

[ ] (Very Impressive) Create a reporting endpoint GET /api/v1/reports/low-stock?threshold=10. This endpoint should query the InventoryItemRepository and return all products that have a total quantity (across all warehouses) below 10.

[ ] (Excellent) Switch the database from H2 to PostgreSQL. Update your application.properties to connect to a real PostgreSQL database (you can run one in Docker). This shows you can work with production-ready databases.

License

This project is licensed under the MIT License.