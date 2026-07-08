# Financial Intelligence AI Platform

# Overview

Financial Intelligence AI Platform is an enterprise-grade Retrieval-Augmented Generation (RAG) application built using Java Spring Boot and ReactJS.

The platform enables organizations to securely upload financial documents, automatically generate vector embeddings using OpenAI models, store them inside PostgreSQL pgvector, perform semantic search, and interact with uploaded documents through an AI-powered chat assistant.

The application follows a production-ready monolithic architecture while incorporating enterprise patterns including asynchronous document processing using Kafka, Redis caching, JWT authentication, Docker containerization, and Kubernetes deployment.

---

# Architecture

<p align="center">
  <img src="frontend/src/assets/Architecture.png" alt="Screenshot" width="800">
</p>

---

# Features

## Authentication

- JWT Authentication
- Refresh Tokens
- Spring Security
- BCrypt Password Encryption

---

## Document Management

- Upload Financial Documents
- PDF Support
- DOCX Support
- TXT Support
- Excel Support
- Metadata Storage
- Upload History

---

## AI & RAG

- Spring AI Integration
- OpenAI GPT
- OpenAI Embeddings
- Vector similarity search using pgvector
- Retrieval-Augmented Generation
- Context Injection
- Context-aware AI Chat Assistant

---

## Semantic Search

- Embedding-based Search
- PostgreSQL pgvector
- Similarity Score
- Search Filters
- Document Ranking

---

## Kafka

- Asynchronous Document Processing
- Upload Events
- Embedding Generation Events
- Kafka Consumer
- Kafka Producer
- KRaft Mode

---

## Redis

- Search Cache
- Chat Cache
- Session Cache

---

## Dashboard

- Upload Statistics
- AI Chat Statistics
- Search Statistics
- Recent Documents
- Recent Conversations

---

## DevOps

- Docker
- Docker Compose
- Kubernetes
- NGINX Ingress
- Health Checks

---

# Technology Stack

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring AI
- Spring Data JPA
- Hibernate
- PostgreSQL
- pgvector
- Redis
- Apache Kafka (KRaft)
- JWT
- Maven

---

## Frontend

- React 19
- Vite 7
- Material UI
- Axios
- React Router
- Context API

---

## Infrastructure

- Docker
- Kubernetes
- NGINX Ingress
- PostgreSQL
- Redis
- Kafka

---


# Backend Modules

```
Authentication

User Management

Document Upload

Kafka Producer

Kafka Consumer

OpenAI Integration

Embedding Service

Semantic Search

AI Chat

Redis Cache

Exception Handling

Configuration

Security

Utility Classes
```

---

# Frontend Modules

```
Login

Dashboard

Document Upload

Semantic Search

AI Chat

Profile

Navbar

Sidebar

Footer

Protected Routes

Reusable Components
```

---

# Database

## PostgreSQL

```
users

roles

documents

document_chunks

chat_history

search_history
```

---

# Vector Database

```
pgvector

Embedding Model

text-embedding-3-small
```

---

# Kafka Topics

```
document-upload

document-processing

embedding-generation

document-indexed
```

---

# Redis Cache

```
Search Results

Chat Responses

User Sessions

Frequently Asked Questions
```

---

# API Endpoints

## Authentication

```
POST

/api/auth/login

/api/auth/register

/api/auth/refresh-token
```

---

## Documents

```
POST

/api/documents/upload

GET

/api/documents

GET

/api/documents/{id}

DELETE

/api/documents/{id}
```

---

## Search

```
POST

/api/search
```

---

## Chat

```
POST

/api/chat
```

---

## User

```
GET

/api/users/profile

PUT

/api/users/profile
```

---

# RAG Workflow

<p align="center">
  <img src="frontend/src/assets/RAG Workflow.png" alt="Screenshot" width="800">
</p>

frontend/src/assets/RAG Workflow.png
---

# Running with Docker

```bash
docker compose up --build
```

---

# Running Kubernetes

```bash
kubectl apply -f kubernetes/
```

---

# Running Backend

```bash
cd backend

mvn clean install

mvn spring-boot:run
```

---

# Running Frontend

```bash
cd frontend

npm install

npm run dev
```

---

# Performance

- Asynchronous Kafka Processing
- Redis Response Caching
- PostgreSQL Index Optimization
- pgvector Similarity Search
- Stateless JWT Authentication
- Kubernetes Horizontal Scaling

---

# Security

- Spring Security
- JWT Authentication
- BCrypt Password Encoding
- CORS Configuration
- Input Validation
- Global Exception Handling
- Secure REST APIs

---

# Author

**Boin Tarun Kumar**

Java Full Stack Developer with GenAI

- Java
- Spring Boot
- Spring AI
- ReactJS
- PostgreSQL
- Kafka
- Redis
- Docker
- Kubernetes
- AWS
- Generative AI

