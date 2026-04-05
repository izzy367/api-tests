# API Tests Project

This project contains automated API tests using RestAssured and TestNG.

## 🔧 Technologies
- Java
- RestAssured
- TestNG
- Maven

## 📌 API
Tests are based on:
https://bookstore.toolsqa.com/swagger/#/

## ✅ Implemented Tests

### 1. Get Books Test
- Verify status code = 200
- Verify first book author and publisher

### 2. Create User Test (Positive)
- Verify status code = 201
- Verify userID exists

### 3. Create User Test (Negative)
- Verify status code = 400
- Verify error message

## ▶️ Run Tests

```bash
mvn clean test
```
