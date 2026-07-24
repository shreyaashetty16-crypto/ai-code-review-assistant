# AI Code Review Assistant

## Project Description
AI Code Review Assistant is a full-stack Java Spring Boot application that reviews Java and Python code using AI. Users can paste code or upload source files to receive AI-generated feedback, including bug detection, security suggestions, performance improvements, and coding best practices.

## Features
- AI Code Review
- Java & Python Code Support
- Paste Code Review
- File Upload (.java, .py)
- Review History
- Delete Review History
- PostgreSQL Database Integration
- REST APIs
- Responsive Frontend

## Technologies Used

### Backend
- Java 24
- Spring Boot
- Spring Data JPA
- Spring Security
- Maven

### Frontend
- HTML
- CSS
- JavaScript

### Database
- PostgreSQL

### AI
- Groq API (Llama Model)

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── config
 ├── resources
```

## API Endpoints

### AI Review

POST
```
/ai/review
```

### Upload File

POST
```
/ai/upload
```

### Review History

GET
```
/ai/history
```

### Get Review By ID

GET
```
/ai/history/{id}
```

### Delete Review

DELETE
```
/ai/history/{id}
```

## Database

PostgreSQL Database

Table: Review

Columns
- id
- code
- language
- review
- model

## How to Run

1. Clone the repository
2. Configure PostgreSQL
3. Add Groq API Key in application.properties
4. Run Spring Boot Application
5. Open

```
http://localhost:8081
```

## Future Enhancements

- JWT Authentication
- Checkstyle Integration
- PMD Integration
- SpotBugs Integration
- PDF Report Generation
- Dashboard Charts

## Author

Shreya Shetty