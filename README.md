# QA API Test Demo

This is a demo API testing project using Java, REST Assured, and JUnit 5.  
It tests the public API at [reqres.in](https://reqres.in).

## 📌 How to Run Tests

1. Install Java 11+ and Maven on your system.
2. Clone this repository or download it.
3. Open a terminal in the project folder.
4. Run:
```bash
mvn clean test
```

## 🧪 Test Scenarios

- GET `/users?page=2` → Returns user list and checks status code 200.
- POST `/users` → Creates a user and validates the response.
- PUT `/users/{id}` → Updates a user and validates the response.
- DELETE `/users/{id}` → Deletes a user and validates the response.
