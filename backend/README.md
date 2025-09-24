# Apartment Management Backend

A Spring Boot REST API for managing apartments, tenants, complaints, and maintenance requests.

## Prerequisites

- Java 17 or higher
- Maven 3.6+

## Getting Started

### Option 1: Using Batch Files (Recommended)

1. **Navigate to the project root directory**

2. **Run the complete application**
   ```bash
   start-app.bat
   ```
   This will start both frontend and backend servers automatically.

### Option 2: Manual Setup

1. **Navigate to the backend directory**
   ```bash
   cd backend
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the backend**
   ```bash
   mvn spring-boot:run
   ```

4. **In a separate terminal, start the frontend**
   ```bash
   npm run dev
   ```

The backend will start on `http://localhost:8081` and the frontend on `http://localhost:5173`

## API Endpoints

### Apartments
- `GET /api/apartments` - Get all apartments
- `GET /api/apartments/{id}` - Get apartment by ID
- `POST /api/apartments` - Create new apartment
- `PUT /api/apartments/{id}` - Update apartment
- `DELETE /api/apartments/{id}` - Delete apartment

### Tenants
- `GET /api/tenants` - Get all tenants
- `GET /api/tenants/{id}` - Get tenant by ID
- `POST /api/tenants` - Create new tenant
- `PUT /api/tenants/{id}` - Update tenant
- `DELETE /api/tenants/{id}` - Delete tenant

### Complaints
- `GET /api/complaints` - Get all complaints
- `GET /api/complaints/{id}` - Get complaint by ID
- `POST /api/complaints` - Create new complaint
- `PUT /api/complaints/{id}` - Update complaint
- `DELETE /api/complaints/{id}` - Delete complaint

### Maintenance Requests
- `GET /api/maintenance-requests` - Get all maintenance requests
- `GET /api/maintenance-requests/{id}` - Get maintenance request by ID
- `POST /api/maintenance-requests` - Create new maintenance request
- `PUT /api/maintenance-requests/{id}` - Update maintenance request
- `DELETE /api/maintenance-requests/{id}` - Delete maintenance request

## Database

The application uses H2 in-memory database. You can access the H2 console at:
`http://localhost:8081/h2-console`

Connection details:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## CORS Configuration

CORS is configured to allow requests from `http://localhost:5173` (Vite default port).

## Project Structure

```
src/main/java/com/example/apartmentmanagement/
├── ApartmentManagementApplication.java
├── config/
│   └── CorsConfig.java
├── controller/
│   ├── ApartmentController.java
│   ├── ComplaintController.java
│   ├── MaintenanceRequestController.java
│   └── TenantController.java
├── model/
│   ├── Apartment.java
│   ├── Complaint.java
│   ├── MaintenanceRequest.java
│   └── Tenant.java
├── repository/
│   ├── ApartmentRepository.java
│   ├── ComplaintRepository.java
│   ├── MaintenanceRequestRepository.java
│   └── TenantRepository.java
└── service/
    ├── ApartmentService.java
    ├── ComplaintService.java
    ├── MaintenanceRequestService.java
    └── TenantService.java
```

## Technologies Used

- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Spring Web
- Maven