# resume-rag-app
AI-powered Resume Q&amp;A and HR Search with Java Spring, pgvector, and local LLMs


🚀 Resume RAG App is a full-stack Java/Spring multi-module project that demonstrates how to integrate local Large Language Models (LLMs) with retrieval-augmented generation (RAG) for private document search.

The application allows you to:

📄 Upload personal resumes (PDFs) and query them in natural language (e.g., “What is Igor’s experience with microservices?”).

👥 Scale to an HR database of resumes to find top candidates based on experience, skills, and domain knowledge.

🔐 Run everything locally with pgvector and Ollama (no external API calls required, ensuring privacy).

💬 Interact through a modern chat-like frontend built with React.

This project shows how enterprises can build privacy-first AI assistants for HR, legal, finance, or any domain requiring secure document Q&A.

🔹 Key Features

Spring Boot Backend – REST APIs for upload, embedding, and querying.

Vector Database (pgvector/Postgres) – for fast semantic search.

LLM Integration – connect to local models via Ollama (or external APIs if preferred).

React Frontend – chat interface + resume upload.

Docker Compose – one-click startup for database + model runtime.

Our project structure:
resume-rag-app/
├── backend/        <-- Spring Boot service (API, RAG logic)
│   └── pom.xml
├── frontend/       <-- React app (managed separately, but Maven module possible)
│   └── pom.xml
└── pom.xml         <-- parent pom


### my installation steps

1. create directories resume-rag-app 
cd resume-rag-app
mkdir backend
2. installed latest stable LTS node version
   sudo n 22 created with recommended util vite

3. create react project with utility vite:
   npm create vite@latest frontend -- --template react
   cd frontend 
4. install basic dependencies
   npm install 
5. install react-router
   npm install react-router-dom 
6. install bootstrap
   npm install bootstrap 
7. to test dev mode of our react app (we should be in directory frontend)
   npm run dev 
8. to test our backend app (we should be in directory backend)
   mvn spring-boot:run
