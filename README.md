# Student Management API

A RESTful API for managing student records with CRUD operations built with Spring Boot and PostgreSQL.

## API Routes

| Method | Endpoint | Description |
|--------|----------|-------------|
| **POST** | `/students` | Register a new student with name and grade (0-10) |
| **GET** | `/students` | Retrieve all registered students (id, name, grade) |
| **GET** | `/students/:id` | Retrieve specific student data by ID |
| **PUT** | `/students/:id` | Update student name and/or grade (0-10) by ID |
| **DELETE** | `/students/:id` | Delete student record by ID |

## Features

- **Database Storage**: Local PostgreSQL database for persistent data storage
- **Complete CRUD Operations**: Full Create, Read, Update, Delete functionality for student records
- **Grade Validation**: Ensures all grades are within the valid range (0-10)
- **Unique Character Field**: All **GET** routes include a field returning the first non-repeating character from the student's name

## Technical Decisions

### Framework Choice
- **Spring Boot**: Selected for its robust features and my familiarity with the framework, enabling faster development and reliable implementation.

### Testing Tools
- **Postman**: Chosen for API testing due to its user-friendly interface and comprehensive testing capabilities.

### Architecture Pattern
- **MVC Structure**: Implemented Model-View-Controller pattern for better code organization, easier maintenance, and improved navigation through the project structure.

### Data Transfer
- **DTO (Data Transfer Object)**: Used DTOs to avoid adding unnecessary fields to the database schema, specifically for the non-repeating character field that's only needed for response formatting.

### Non-Repeating Character Algorithm
- **Two-Step HashMap Approach**:
  1. **First Pass**: Calculate frequency of each character in the name
  2. **Second Pass**: Identify and return the first character with a frequency of exactly one occurrence

## Getting Started

1. Clone the repository
2. Configure your PostgreSQL database connection in `application.properties`
3. Run the application using your IDE or command line
4. Use Postman or similar tools to test the API endpoints

## Database Schema

The application uses a simple student table with the following fields:
- `id` (Primary Key)
- `name` (String)
- `grade` (Float, range: 0.0-10.0)
