# 🛒 Full-Stack E-Commerce Web Application

A full-stack online shopping app with a **customer storefront** and an **admin dashboard**, built with **Java 17 + Spring Boot** on the back end and **React** on the front end.

Built as a project-based internship with AI Variant, as part of the ExcelR Full Stack Java Developer course (2025).

## ✨ Features

**Customers**
- Register and log in (JWT authentication)
- Browse products with a home page carousel
- Add items to cart and check out
- Pay with Razorpay (test mode)
- Track orders and view order history

**Admins**
- Dashboard with sales charts and stats
- Add, update and delete products
- Manage orders and view customers

## 🛠 Tech Stack

| Layer | Technologies |
|---|---|
| Back end | Java 17, Spring Boot, Spring Security, JWT, Spring Data JPA |
| Database | MySQL |
| Front end | React, Redux, Material UI, Tailwind CSS, Axios |
| Payments | Razorpay |
| API docs | Swagger (springdoc-openapi) |
| Tools | Maven, Postman, Git |

## 🚀 Running Locally

**Back end**
1. Create a MySQL database
2. Update the database settings in `src/main/resources/application.properties`
3. Run: `./mvnw spring-boot:run` (starts on port 5454)

**Front end**
1. Run: `npm install`
2. Run: `npm start`

## 📚 What I Learned
- Building and securing REST APIs with Spring Security and JWT
- Designing relational data models with JPA and MySQL
- Managing front-end state with Redux
- Testing APIs end-to-end with Postman

## 👤 Author
**Parth Bhilare** · [LinkedIn](https://www.linkedin.com/in/parth-bhilare-uk)
