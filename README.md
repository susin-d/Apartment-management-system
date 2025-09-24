# Apartment Management System

A full-stack apartment management application with React frontend and Spring Boot backend.

## Features

- **Role-based Access Control**: Admin, Owner, Tenant, and Demo user roles
- **Property Management**: Manage apartments, tenants, complaints, and maintenance requests
- **Real-time Updates**: Live data synchronization between frontend and backend
- **Demo Mode**: Try different user roles instantly
- **Responsive Design**: Modern UI with dark mode support

## Quick Start

### Prerequisites
- Java 17+
- Node.js 16+
- Maven 3.6+

### Running the Application

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd apartment-management
   ```

2. **Start both frontend and backend**
   ```bash
   # Windows
   start-app.bat

   # Linux/Mac
   ./start-app.sh
   ```

   Or manually:
   ```bash
   # Terminal 1 - Backend
   cd backend
   mvn spring-boot:run

   # Terminal 2 - Frontend
   npm run dev
   ```

3. **Access the application**
   - Frontend: http://localhost:5173
   - Backend API: http://localhost:8081
   - H2 Database Console: http://localhost:8081/h2-console

## Demo Users

The application comes with pre-configured demo users:

| Name | Role | Email | Apartment |
|------|------|-------|-----------|
| Alice Johnson | Tenant | alice@example.com | 101 |
| Bob Smith | Tenant | bob@example.com | 202 |
| Charlie Brown | Tenant | charlie@example.com | 301 |
| David Williams | Owner | david@example.com | - |
| Eve Davis | Admin | eve@example.com | - |
| Demo User | Demo | demo@example.com | - |

## Project Structure

```
├── backend/                 # Spring Boot API
│   ├── src/main/java/
│   │   └── com/example/apartmentmanagement/
│   │       ├── controller/  # REST controllers
│   │       ├── model/      # JPA entities
│   │       ├── repository/ # Data repositories
│   │       └── service/    # Business logic
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── import.sql      # Initial data
│   └── pom.xml
├── components/              # React components
├── hooks/                   # Custom React hooks
├── api.ts                   # API client functions
├── types.ts                 # TypeScript interfaces
├── constants.ts             # Static data (legacy)
└── start-app.bat           # Windows launcher
```

## API Endpoints

- `GET/POST/PUT/DELETE /api/apartments`
- `GET/POST/PUT/DELETE /api/tenants`
- `GET/POST/PUT/DELETE /api/complaints`
- `GET/POST/PUT/DELETE /api/maintenance-requests`

## Technologies Used

### Backend
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Maven

### Frontend
- React 18
- TypeScript
- Vite
- Tailwind CSS

## Development

### Backend Development
```bash
cd backend
mvn spring-boot:run
```

### Frontend Development
```bash
npm install
npm run dev
```

## Database

The application uses H2 in-memory database that gets populated with sample data on startup.

**Connection Details:**
- URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: `password`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License.
