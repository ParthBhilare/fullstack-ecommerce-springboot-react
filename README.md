# 🛒 Full-Stack E-Commerce Web Application

A team-built online shopping app with a **customer storefront** and an **admin dashboard**, using **Java 17 + Spring Boot** on the back end and **React** on the front end.

Built as a team project during a project-based internship with AI Variant, as part of the ExcelR Full Stack Java Developer course (2025).

## 👤 My Contribution
I developed the **admin dashboard** in React:
- Sales and earnings charts (ApexCharts)
- Tables for recent orders, products and customers
- Forms to create and update products
- Connected the dashboard to the back-end REST APIs with Axios

## ✨ App Features
- Customer registration and login (JWT authentication)
- Product browsing, cart and checkout
- Razorpay payments (test mode)
- Order tracking and order history
- Admin product and order management

## 🛠 Tech Stack

| Layer | Technologies |
|---|---|
| Back end | Java 17, Spring Boot, Spring Security, JWT, Spring Data JPA |
| Database | MySQL |
| Front end | React, Redux, Material UI, Tailwind CSS, ApexCharts, Axios |
| Tools | Maven, Postman, Git |

## 🔐 Configuration
Secrets are read from environment variables, not stored in the code:
`DB_PASSWORD`, `JWT_SECRET`, `RAZORPAY_KEY_ID`, `RAZORPAY_KEY_SECRET`

## 🚀 Running Locally
**Back end:** set the environment variables above, then run `./mvnw spring-boot:run` (port 5454)
**Front end:** `npm install`, then `npm start`

## 👤 Author
**Parth Bhilare** · [LinkedIn](https://www.linkedin.com/in/parth-bhilare-uk)
