# Spring Boot AI Chat API

A conversational AI Chatbot backedn built with Java Spring Boot and Ollama (llama3.2).Runs completely locally  - zero cost, zero internet required.

----------------------------------------------------------

## Architecture

Client (curl/Postman)
↓
Spring Boot REST API (port 8080)
↓
Ollama Local AI Server (port 11434)
↓
llama3.2 Model (runs on your machine)

-----------------------------------------------------------

## 🚀 Features

- 💬 AI Chat with conversation memory
- 🏥 Health check endpoint
- 🗑️ Clear chat history
- 🆓 100% free — runs locally using Ollama
- ☕ Built with Java 21 + Spring Boot 3.5

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 3.5 | REST API framework |
| Ollama | Local AI model runner |
| llama3.2 | AI language model |
| Maven | Build tool |

----------------------------------------------------------------

## ⚙️ Prerequisites

- Java 21
- Ollama installed
- llama3.2 model pulled

-----------------------------------------------------------------

## 🔧 Setup & Run

### 1. Install Ollama
```bash
brew install ollama
```

### 2. Pull llama3.2 model
```bash
ollama pull llama3.2
```

### 3. Start Ollama server
```bash
ollama serve
```

### 4. Run Spring Boot app
```bash
./mvnw spring-boot:run
```
------------------------------------------------------------


## 📡 API Endpoints

### Chat with AI
```bash
curl -X POST http://localhost:8080/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message": "What is Java?"}'
```

### Health Check
```bash
curl http://localhost:8080/api/health
```

### Clear Chat History
```bash
curl -X DELETE http://localhost:8080/api/chat/history
```

------------------------------------------------------------------

## 📂 Project Structure
src/main/java/com/ai/chatapp/
├── ChatappApplication.java   # Entry point
├── ChatController.java       # REST endpoints
├── ChatRequest.java          # Request model
├── ChatResponse.java         # Response model
└── OllamaService.java        # AI service logic

------------------------------------------------------------------

## 🔮 Future Enhancements

- Switch to Anthropic Claude / Groq API
- Deploy to AWS EC2
- Add RAG (document Q&A)
- Add streaming responses
- Add Angular frontend

-------------------------------------------------------------------

## 👨‍💻 Author

**Manikandan S** — Java Backend Developer transitioning to AI Engineering

[![GitHub](https://img.shields.io/badge/GitHub-Manikandansekm-black)](https://github.com/Manikandansekm)