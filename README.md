<<<<<<< HEAD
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
=======
Apartment Management System - Full-Stack Application with Java Backend and Tailwind CSS Frontend

## 1. Introduction

The Apartment Management System is a modern, web-based platform designed to streamline and automate the daily operations of apartment complexes. This system provides a unified interface for managing tenant information, maintenance requests, complaints, and apartment listings.

This project leverages a robust Java backend for security and scalability, combined with a highly responsive and visually appealing Tailwind CSS and HTML frontend. This separation of concerns allows for a fast, modern user experience built on a powerful, enterprise-grade foundation.

## 2. Problem Statement

Traditional apartment management suffers from significant inefficiencies that a modern web application can solve:

- Fragmented Data: Tenant records, maintenance logs, and payment histories are often scattered, leading to miscommunication and errors.
- Delayed Responses: Lack of a centralized system for maintenance and complaint tracking results in slow resolution times and frustrated tenants.
- Outdated User Interfaces: Many existing solutions have clunky, non-responsive interfaces that are difficult to use, especially on mobile devices.
- Design and Development Bottlenecks: Traditional CSS can be slow to write and hard to maintain. A utility-first framework is needed to accelerate UI development and ensure consistency.

A full-stack application with a Java backend and a Tailwind CSS frontend is the ideal solution to provide a secure, integrated platform with a cutting-edge user interface.

## 3. Objectives

- To develop a secure, multi-user web application with role-based access control for Tenants, Owners, and Administrators.
- To build a fast, responsive, and mobile-first user interface using HTML and the Tailwind CSS framework.
- To create a clean, modern, and visually appealing design without writing custom CSS files, leveraging utility classes for rapid development.
- To enable tenants to submit, view, and track their maintenance requests and complaints in real-time.
- To offer a comprehensive dashboard for owners and administrators to manage apartments, tenants, and work orders.
- To build the backend on the robust and widely-adopted Spring Boot framework, serving data via a REST API.
- To utilize a powerful SQL database (MySQL/PostgreSQL) for reliable and scalable data persistence.

## 4. Scope

- User Management: Secure user registration, login, and profile management with distinct roles.
- Core Modules:
  - Tenant and Apartment Management
  - Maintenance Request Tracking
  - Complaint Management
- User Interface: A modern, single-page application (SPA) experience built with HTML, styled with Tailwind CSS, and powered by JavaScript to interact with the backend API.
- Data Storage: All application data will be stored in a relational SQL database.

Out of Scope: Direct online payment gateway integration and third-party notification systems will be considered for future enhancements.

## 5. Tools and Technologies Used

- Backend Framework: Spring Boot - For creating a stand-alone, production-grade REST API with features like dependency injection, security, and data access.
- Frontend Styling: Tailwind CSS - A utility-first CSS framework for rapidly building custom user interfaces directly in the HTML markup.
- Frontend Templating/Rendering: Thymeleaf (or similar templating engine) integrated with Spring Boot to serve dynamic HTML pages.
- Frontend Interactivity: JavaScript (e.g., Alpine.js or vanilla JS with Fetch API) - To handle user events, API calls, and dynamic UI updates without a heavy frontend framework.
- Database: MySQL or PostgreSQL
- Data Access: Spring Data JPA / Hibernate
- Security: Spring Security (for securing the REST API)
- Server: Embedded Apache Tomcat (provided by Spring Boot)
- Build Management: Apache Maven or Gradle
- Frontend Build: Node.js/NPM (to compile Tailwind CSS)

## 6. System Architecture

The application will follow a decoupled architecture where the backend and frontend are distinct but communicate via a REST API.

### Backend (Java/Spring Boot):

- Controllers (@RestController): Expose RESTful endpoints (e.g., /api/tenants, /api/requests) that handle incoming HTTP requests and return data in JSON format.
- Services (@Service): Contain the core business logic of the application.
- Model (@Entity & Repositories): Define the data structure and provide the data access layer to interact with the database.

### Frontend (HTML/Tailwind CSS/JavaScript):

- HTML Files: Define the structure and content of the web pages. Tailwind CSS utility classes will be used directly in the markup for styling.
- Tailwind CSS: A tailwind.config.js file will define the project's design system (colors, spacing, fonts). The Tailwind CLI (or a build tool like Vite) will scan the HTML files and generate a highly optimized output.css file containing only the necessary styles.
- JavaScript: Client-side scripts will be used to fetch data from the backend REST API and dynamically update the HTML DOM. For example, when a user navigates to the dashboard, a JavaScript function will call the /api/requests endpoint and render the response in a table.

## 7. Frontend Implementation with Tailwind CSS

The frontend will be built with a focus on modern design, responsiveness, and a great user experience.

### Visual Design and Theming:

- Custom Design System: The tailwind.config.js file will be customized with a unique color palette (e.g., primary, secondary colors), font families, and spacing units to ensure brand consistency.
- Dark Mode: Tailwind's built-in dark: variant will be used to easily create a stunning dark mode theme that can be toggled by the user.

### Responsive, Mobile-First Components:

- Utility-First Approach: All components (buttons, forms, cards, navigation bars) will be built directly in HTML using Tailwind's responsive utility classes (md:, lg:, xl:). This ensures every component is perfectly adapted for all screen sizes, from mobile to desktop.

Example: Responsive Card Component

```html
<!-- A card that is full-width on mobile and has a max-width on larger screens -->
<div class="w-full max-w-md mx-auto bg-white dark:bg-gray-800 rounded-xl shadow-md overflow-hidden md:max-w-2xl m-4">
  <div class="p-8">
    <div class="uppercase tracking-wide text-sm text-indigo-500 dark:text-indigo-400 font-semibold">Maintenance Request</div>
    <p class="block mt-1 text-lg leading-tight font-medium text-black dark:text-white">Leaky Faucet in Kitchen</p>
    <p class="mt-2 text-gray-500 dark:text-gray-400">The faucet has been dripping for the past two days. Requires immediate attention.</p>
    <div class="mt-4">
      <span class="inline-block bg-yellow-200 text-yellow-800 text-xs px-2 rounded-full uppercase font-semibold tracking-wide">In Progress</span>
    </div>
  </div>
</div>
```

### Interactive and User-Friendly Interface:

- Forms: Forms will be styled for clarity and usability, with clear focus states and validation messages. Tailwind's form plugin can be used for beautiful default styles.
- Data Tables/Grids: Data will be displayed in clean, responsive tables. Hover effects and striped rows (hover:bg-gray-100, odd:bg-gray-50) will enhance readability.
- Interactive Elements: JavaScript (or a lightweight library like Alpine.js) will be used to handle modals, dropdowns, and other interactive UI components, providing a smooth, SPA-like feel without the overhead of a large framework.

## 8. Flow of Operations

1. A user navigates to the web application's URL.
2. Spring Boot, using Thymeleaf, serves the initial login.html page. The page is already styled with Tailwind CSS classes.
3. The user enters their credentials and clicks "Login". A JavaScript function sends these credentials to the backend's /api/auth/login endpoint.
4. The backend's Spring Security layer validates the credentials and returns a JSON Web Token (JWT).
5. The JWT is stored in the browser. The user is redirected to their dashboard page (e.g., dashboard.html).
6. On the dashboard, a JavaScript function makes an authenticated API call (with the JWT) to an endpoint like /api/requests to fetch the user's data.
7. The received JSON data is then used to dynamically generate and insert HTML content (e.g., rows in a maintenance request table) into the page. All user interactions are handled by client-side JavaScript, which communicates with the Java backend API.
>>>>>>> 3fddc57bd248050ccd2fa5ad590d14472ef5e15f
