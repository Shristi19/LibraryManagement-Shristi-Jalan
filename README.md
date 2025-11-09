# Library Management System

A RESTful API for managing a library system with book inventory, user management, and borrowing operations.

## Features

- User authentication with JWT tokens
- Role-based access control (Client and Librarian)
- Book inventory management
- Borrowing and returning books
- Borrow history tracking
- Overdue fine calculation


## Getting Started

### 1. Clone/Extract the Project

```bash
cd library-management-system
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Testing the API

### Option 1: Using Swagger UI (Recommended)

Open your browser and go to: `http://localhost:8080/swagger-ui.html`

**To test protected endpoints:**

1. Login using the authentication endpoint - using the creds in teh table below in the body , in json format
   eg Librarian login
    { 
   "email": "librarian@library.com",
   "password": "password123"
   
     }
2. Copy the data.token from the response
3. Click the "Authorize" button (green lock icon)
4. Enter: token
5. Click Authorize
6. Now you can test all endpoints

## Sample User Accounts

The application comes with pre-loaded test accounts: Thisis in the data intializer setup 

| Role | Email | Password |
|------|-------|----------|
| Librarian | librarian@library.com | password123 |
| Client | client1@library.com | password123 |
| Client | client2@library.com | password123 |

## API Endpoints

### Authentication 
- `POST /api/v1/auth/register/client` - Register new client
- `POST /api/v1/auth/register/librarian` - Register new librarian
- `POST /api/v1/auth/login` - Login and get JWT token

### Books
- `GET /api/v1/books` - Get all books 
- `GET /api/v1/books/{id}` - Get book by ID 
- `GET /api/v1/books/available` - Get available books
- `GET /api/v1/books/search?query=java` - Search books 

### Client Operations (Requires CLIENT role)
- `POST /api/v1/client/borrow` - Borrow a book
- `POST /api/v1/client/return/{borrowRecordId}` - Return a book
- `GET /api/v1/client/history` - View borrowing history

### Librarian Operations (Requires LIBRARIAN role)
- `POST /api/v1/librarian/books` - Add new book
- `PUT /api/v1/librarian/books/{id}` - Update book details
- `DELETE /api/v1/librarian/books/{id}` - Remove book
- `GET /api/v1/librarian/borrow-records` - View all borrow records
- `GET /api/v1/librarian/borrow-records/overdue` - View overdue books




