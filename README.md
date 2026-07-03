# API Automation Testing Framework - JSONPlaceholder

## 📌 Project Overview

This project is an automated API testing framework built using **REST Assured** and **TestNG**.  
It is designed to test REST API endpoints from the public service **JSONPlaceholder**.

The framework validates HTTP responses, status codes, and response data for CRUD operations.

---

## 🛠️ Technologies Used

- Java 21
- REST Assured
- TestNG
- Maven
- Jackson Databind

---

## 📂 Project Structure

- **base**
    - BaseTest (setup for REST Assured)

- **tests**
    - PostsTests (CRUD tests for posts endpoint)
    - UsersTests (GET users endpoint tests)
    - CommentsTests (GET comments endpoint tests)

- **models**
    - Post (POJO class for request/response mapping)

- **utils**
    - TestData (test data helper methods)

---

## 🌐 API Under Test

This framework uses the public API:

- https://jsonplaceholder.typicode.com

Endpoints tested:
- /posts
- /posts/{id}
- /users
- /comments

---

## 🚀 How to Run Tests

### Run all tests using Maven:

mvn test

Run using TestNG suite:

mvn test -DsuiteXmlFile=testng.xml

---

🧪 Test Coverage

The framework includes:

- ✔ GET requests

- ✔ POST requests

- ✔ DELETE requests

- ✔ Positive test scenarios

- ✔ Negative test scenarios

- ✔ Response validation (status codes and body)

---
📊 Example Test Cases
- Get post by ID
- Get all posts
- Create new post
- Delete post
- Get users
- Get comments by post ID

---

📌 Purpose of the Project

This project was created for learning and demonstrating API test automation skills as part of QA training.
It shows understanding of REST API testing principles and automation framework design.

---

👨‍💻 Author

Rastko Ristovic

---

```md
## 📈 Possible Improvements

- Add Allure reporting
- Add data-driven testing
- Add schema validation
- Add logging (Request/Response logging)
- CI integration (GitHub Actions)