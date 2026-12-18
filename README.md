# HelpDesk Ticket Management System

A web-based HelpDesk Ticket Management System developed using Java, Spring Boot, PostgreSQL, HTML, CSS, and JavaScript. It helps organizations manage support requests, assign tickets, track progress, and communicate through comments.

## Project Overview

The system provides three types of users:

- **Admin:** Manages users, tickets, priorities, assignments, and dashboard statistics.
- **Support:** Views assigned tickets, updates ticket status, and adds comments.
- **Employee:** Creates support tickets, tracks ticket progress, and communicates with support staff.

## Technologies Used

### Frontend

- HTML5
- CSS3
- JavaScript
- Fetch API

### Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication
- Maven

### Database

- PostgreSQL

### Development Tools

- IntelliJ IDEA
- Visual Studio Code
- PostgreSQL

## Key Features

### Authentication and Security

- User registration and login
- JWT-based authentication
- Password encryption using BCrypt
- Role-based access control

### Employee Module

- Create support tickets
- View personal tickets
- Track ticket status
- Add comments to tickets

### Support Module

- View assigned tickets
- Update ticket status
- Add resolution comments

### Admin Module

- View all tickets and users
- Assign tickets to support employees
- Change ticket priorities
- Manage user roles
- Delete tickets
- View dashboard statistics

## Project Structure

```text
helpdesk/
│
├── helpdesk-backend/
│   ├── src/main/java/com/helpdesk/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── repository/
│   │   ├── security/
│   │   └── service/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
├── helpdesk-frontend/
│   ├── admin/
│   ├── employee/
│   ├── support/
│   ├── css/
│   ├── js/
│   ├── index.html
│   ├── login.html
│   └── register.html
│
├── .gitignore
└── README.md
```

## Database Configuration

Create a PostgreSQL database named:

```sql
CREATE DATABASE helpdesk_db;
```

Configure the following environment variables before running the backend:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`

Never commit actual database passwords or JWT secrets to GitHub.

## How to Run the Project

### 1. Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### 2. Configure PostgreSQL

Create the `helpdesk_db` database and configure your database credentials.

### 3. Run the Backend

Open `helpdesk-backend` in IntelliJ IDEA.

Configure the required environment variables and run:

`HelpdeskBackendApplication.java`

Backend URL:

`http://localhost:8081`

### 4. Run the Frontend

Open `helpdesk-frontend` in Visual Studio Code and start the Live Server extension.

Open the frontend using the Live Server URL.

## Future Enhancements

- Email notifications
- Ticket search and filtering
- Pagination
- File attachments
- Advanced dashboard reports

## Author

Java Full Stack Developer | BE Computer Science Engineering

## License

This project is available for learning and educational purposes.
## Application Screenshots

### 1. Login Page
![Login Page](screenshots/login.png)

### 2. Registration Page
![Registration Page](screenshots/register.png)

### 3. Employee Dashboard
![Employee Dashboard](screenshots/employee-dashboard.png)

### 4. Support Dashboard
![Support Dashboard](screenshots/support-dashboard.png)

### 5. Admin Dashboard
![Admin Dashboard](screenshots/admin-dashboard.png)

### 6. Manage Tickets
![Manage Tickets](screenshots/manage-tickets.png)