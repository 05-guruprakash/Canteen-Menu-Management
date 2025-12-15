# College Canteen Menu Management API

This is a Spring Boot REST API for managing food items in a college canteen.

## Features
- Add new food items
- View all items
- Update an item
- Delete an item
- Input validation and proper error handling

## Tech Stack
- Java 21
- Spring Boot 4.0
- Spring Data JPA(Jakarta EE)
- H2 Database

## How to Run
1. Clone the repository
2. Open in IntelliJ / VS Code
3. Run the main Spring Boot application
4. Access API at `http://localhost:8080`

## API Endpoints

### Create Item
POST `/api/items`
```json
{
  "name": "Mushroom Puff",
  "price": 15,
  "category": "Snack",
  "availability": true
}
