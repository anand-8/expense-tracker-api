# Expense Tracker API

A RESTful backend application built with **Java and Spring Boot** to manage personal income and expense transactions. The application provides transaction management, financial summaries, date-range filtering, pagination and sorting, with MySQL for persistent data storage.

## Features

- Create, retrieve, update and delete transactions.
- Track income and expenses separately.
- Associate transactions with users.
- Calculate total income and expenses.
- Calculate current financial balance.
- Retrieve total transaction count.
- Filter transactions by date range.
- Generate date-filtered financial summaries.
- Paginate transaction results.
- Sort transactions by supported fields and direction.
- Validate transaction input and date ranges.
- Handle invalid requests using global exception handling.
- Store data persistently using MySQL.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs
- Postman
- Git and GitHub

## Architecture

The application follows a layered architecture:

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic and validation.
- **Repository:** Handles database operations using Spring Data JPA.
- **Entity:** Represents database tables.
- **DTO:** Controls API request and response structures.
- **Exception:** Handles application exceptions globally.

## API Endpoints

### Transactions

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/transactions?userId=1` | Create transaction |
| GET | `/api/transactions?userId=1` | Retrieve transactions |
| GET | `/api/transactions/{id}?userId=1` | Retrieve transaction by ID |
| PUT | `/api/transactions/{id}?userId=1` | Update transaction |
| DELETE | `/api/transactions/{id}?userId=1` | Delete transaction |

### Financial Summary

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/transactions/summary?userId=1` | Retrieve financial summary |

### Date-Range Filtering

Both transaction retrieval and financial summary endpoints support optional date parameters.

Example:

```http
GET /api/transactions?userId=1&startDate=2026-11-01&endDate=2026-11-30
```

```http
GET /api/transactions/summary?userId=1&startDate=2026-11-01&endDate=2026-11-30
```

### Pagination and Sorting

The transaction retrieval endpoint supports pagination and sorting.

Example:

```http
GET /api/transactions?userId=1&page=0&size=10&sortBy=transactionDate&direction=DESC
```

Supported sorting fields:

- `transactionDate`
- `amount`
- `createdAt`

Sorting directions:

- `ASC`
- `DESC`

Default pagination settings:

- Page: `0`
- Page size: `10`
- Sort field: `transactionDate`
- Direction: `DESC`

The paginated response includes:

- Transactions
- Current page
- Page size
- Total elements
- Total pages
- Last-page indicator

### Example Financial Summary Response

```json
{
  "totalIncome": 50000.00,
  "totalExpenses": 18000.00,
  "balance": 32000.00,
  "totalTransactions": 4
}
```

## Validation and Exception Handling

The application validates transaction inputs, including:

- Transaction amount must be greater than zero.
- Description cannot be empty.
- Category cannot be empty.
- Transaction type is required.
- Transaction date is required.
- Start date cannot be after end date.
- Pagination and sorting parameters are validated.

A global exception handler provides structured error responses for handled application exceptions.

## Setup Instructions

1. Clone the repository.

```bash
git clone https://github.com/anand-8/expense-tracker-api.git
```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database named `expense_tracker`.

4. Configure the following environment variables:

```properties
DB_URL=jdbc:mysql://localhost:3306/expense_tracker
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

5. Configure the active Spring profile if required for local development.

6. Run the Spring Boot application.

The application will start on:

```text
http://localhost:8080
```

## Testing

API endpoints have been tested using Postman, including:

- Transaction CRUD operations.
- Financial summary calculations.
- Date-range filtering.
- Pagination and sorting.
- Invalid date-range handling.
- Input validation.

## Future Improvements

- JWT authentication and authorization.
- Replace temporary `userId` request parameters with authenticated user identity.
- Unit and integration testing.
- Swagger/OpenAPI documentation.
- Deployment and production configuration.

## Author

**Anand**

GitHub: [anand-8](https://github.com/anand-8)
