# Order Management System (OMS)

[![Java](https://img.shields.io/badge/Java-17-blue)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-blue)](https://www.postgresql.org/)
[![Docker](https://img.shields.io/badge/Docker-Yes-blue)](https://www.docker.com/)
[![Terraform](https://img.shields.io/badge/Terraform-Yes-blue)](https://www.terraform.io/)
[![CI/CD](https://img.shields.io/badge/CI%2FCD-GitHub_Actions-blue)](https://github.com/features/actions)
[![Status](https://img.shields.io/badge/Status-In%20Development-orange)](https://github.com/)

---

## 📌 Project Description

Order Management System (OMS) is a scalable REST API built with Spring Boot for managing users, products, and orders.  
It includes JWT authentication, validation, Docker containerization, Terraform-based infrastructure provisioning, and CI/CD pipelines.  

**⚠️ This project is currently under active development.**

---

## 🧩 Features

- User management (create and list users)  
- Product management (create and list products)  
- Order creation with multiple items  
- Order status tracking: `CREATED`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELLED`  
- Input validation with DTOs  
- JWT-based authentication  
- Swagger API documentation  
- PostgreSQL integration  
- Docker + Docker Compose for easy setup  
- Terraform for AWS infrastructure provisioning  
- CI/CD pipeline using GitHub Actions  

---

## 🏗️ Architecture

com.oms
├─ controller # REST Controllers using DTOs and Validation
├─ service # Business logic
├─ repository # Spring Data JPA repositories
├─ model # Entities & Enums
├─ dto # DTOs for request/response
├─ security # JWT & Spring Security
└─ OrderManagementApplication.java


---

## ⚡ Technologies Used

- **Language:** Java 17  
- **Framework:** Spring Boot 3.2  
- **Database:** PostgreSQL 15  
- **Authentication:** JWT  
- **Validation:** Jakarta Validation (`@Valid`)  
- **API Docs:** Swagger / OpenAPI  
- **Containerization:** Docker, Docker Compose  
- **Infrastructure as Code:** Terraform  
- **CI/CD:** GitHub Actions  

---

## 🚀 Getting Started

### Prerequisites
- Java 17  
- Maven  
- Docker & Docker Compose  
- Optional: Terraform & AWS account

### Run Locally with Docker
```bash
docker-compose up --build
