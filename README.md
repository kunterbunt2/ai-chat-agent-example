# AI Chat Agent Example

A Spring Boot application that demonstrates how to integrate local Large Language Models (LLMs) using Spring AI and Ollama. This project runs completely offline using Docker and supports GPU acceleration for optimal performance.

## 🚀 Features

- **Offline AI Chat**: Run LLMs locally without internet dependency
- **Spring AI Integration**: Built with Spring Boot 3.4.5 and Spring AI 1.0.1
- **GPU Acceleration**: NVIDIA GPU support for faster inference
- **High-Quality Model**: Uses Llama 3.2 3B Instruct FP16 model for better responses
- **Docker Containerized**: Easy deployment with Docker Compose
- **Comprehensive Testing**: Automated tests for logical reasoning capabilities

## 📋 Requirements

### Hardware Requirements
- **GPU**: NVIDIA GPU with at least **8GB VRAM** (recommended for optimal performance)
  - The Llama 3.2 3B FP16 model requires ~6.4GB of memory
  - Additional VRAM needed for processing overhead
- **RAM**: Minimum 16GB system RAM
- **Storage**: At least 10GB free disk space for models and Docker images

### Software Requirements
- **Operating System**: Windows 10/11, macOS, or Linux
- **Docker Desktop**: Latest version with GPU support enabled
- **Java**: JDK 21 or higher
- **Maven**: 3.6+ (for building the application)
- **Git**: For cloning the repository

## 🛠️ Setup Instructions

### 1. Install Prerequisites

#### Install Docker Desktop
1. Download and install [Docker Desktop](https://www.docker.com/products/docker-desktop/)
2. Enable GPU support in Docker Desktop settings:
   - Go to Settings → Resources → WSL Integration (Windows) or Settings → Resources (Mac/Linux)
   - Enable GPU acceleration if available

#### Install Java 21
- Download from [Oracle JDK](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) or [OpenJDK](https://openjdk.org/projects/jdk/21/)
- Verify installation: `java -version`

#### Install Maven
- Download from [Apache Maven](https://maven.apache.org/download.cgi)
- Verify installation: `mvn -version`

### 2. Clone the Repository

```bash
git clone <your-repository-url>
cd ai-chat-agent-example
```

### 3. Start Ollama with Docker

```bash
# Start Ollama service
docker-compose -f docker-compose-ollama.yml up -d

# Wait for Ollama to be healthy (check with)
docker ps
```

### 4. Download the AI Model

```bash
# Pull the Llama 3.2 3B FP16 model (this will take several minutes)
docker exec ollama-agent-ollama-1 ollama pull llama3.2:3b-instruct-fp16

# Verify the model is downloaded
docker exec ollama-agent-ollama-1 ollama list
```

Expected output should show:
```
NAME                         ID              SIZE      MODIFIED
llama3.2:3b-instruct-fp16    195a8c01d91e    6.4 GB    X minutes ago
```

### 5. Build and Test the Application

```bash
# Build the project
mvn clean compile

# Run tests to verify everything works
mvn test
```

### 6. Run the Application

```bash
# Start the Spring Boot application
mvn spring-boot:run
```

The application will start on `http://localhost:8080` and connect to the local Ollama instance.

## 🔧 Configuration

The application is configured in `src/main/resources/application.properties`:

```properties
# Ollama Configuration
spring.ai.ollama.base-url=http://localhost:11434
spring.ai.ollama.chat.enabled=true
spring.ai.ollama.chat.options.model=llama3.2:3b-instruct-fp16
spring.ai.ollama.chat.options.temperature=0.8
spring.ai.ollama.chat.options.top-k=10
spring.ai.ollama.chat.options.top-p=0.9
```

### Model Options
- **llama3.2:3b-instruct-fp16**: High-quality FP16 model (6.4GB) - **Recommended**
- **llama3.2:3b**: Standard quantized model (2.0GB) - Faster but lower quality
- **llama3.1:8b**: Larger model (4.9GB) - Better quality but requires more resources

To switch models, change the `spring.ai.ollama.chat.options.model` property and ensure the model is pulled in Ollama.

## 🧪 Testing

The project includes comprehensive tests to verify AI functionality:

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ChatAgentLogicalTest
```

Tests verify the AI can handle:
- Mathematical calculations
- Geographic knowledge
- Literature questions
- Scientific facts
- Logical reasoning

## 🐳 Docker Management

### Useful Commands

```bash
# Start Ollama
docker-compose -f docker-compose-ollama.yml up -d

# Stop Ollama
docker-compose -f docker-compose-ollama.yml down

# View logs
docker-compose -f docker-compose-ollama.yml logs -f

# Check Ollama status
curl http://localhost:11434/api/tags

# List available models
docker exec ollama-agent-ollama-1 ollama list

# Remove a model to free space
docker exec ollama-agent-ollama-1 ollama rm <model-name>
```

### Resource Monitoring

Use the included batch file to monitor GPU usage:
```bash
# Windows
gpu-monitor.bat

# Or manually check
nvidia-smi
```

## 🚨 Troubleshooting

### Common Issues

#### "Connection refused" or Ollama not responding
```bash
# Check if Ollama container is running
docker ps | grep ollama

# Restart Ollama
docker-compose -f docker-compose-ollama.yml restart
```

#### Out of Memory Errors
- Ensure you have sufficient VRAM (8GB+ recommended)
- Try a smaller model like `llama3.2:3b` instead of the FP16 version
- Close other GPU-intensive applications

#### Model Download Fails
```bash
# Check internet connection and try again
docker exec ollama-agent-ollama-1 ollama pull llama3.2:3b-instruct-fp16

# Or try alternative model
docker exec ollama-agent-ollama-1 ollama pull llama3.2:3b
```

#### Java/Maven Issues
- Ensure Java 21+ is installed: `java -version`
- Ensure Maven is configured: `mvn -version`
- Clear Maven cache: `mvn clean`

## 📁 Project Structure

```
ai-chat-agent-example/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   └── Application.java          # Main Spring Boot application
│   │   └── resources/
│   │       └── application.properties    # Configuration
│   └── test/
│       └── java/org/example/
│           └── ChatAgentLogicalTest.java # AI functionality tests
├── docker-compose-ollama.yml            # Ollama Docker configuration
├── gpu-monitor.bat                      # GPU monitoring utility
├── ollama-helper.bat                    # Ollama management helper
├── pom.xml                              # Maven dependencies
└── README.md                            # This file
```

## 🔧 Development

### Adding New Features
1. Modify `Application.java` to add new chat agent functionality
2. Update `application.properties` for configuration changes
3. Add tests in `ChatAgentLogicalTest.java` to verify new features
4. Run `mvn test` to ensure everything works

### Switching Models
1. Pull the new model: `docker exec ollama-agent-ollama-1 ollama pull <model-name>`
2. Update `application.properties` with the new model name
3. Restart the application: `mvn spring-boot:run`

## 📖 API Usage

The `ChatAgent` class provides a simple interface:

```java
@Autowired
private ChatAgent chatAgent;

// Ask a question
String response = chatAgent.ask("What is the capital of France?");
System.out.println(response); // "The capital of France is Paris."
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch: `git checkout -b feature-name`
3. Make your changes and add tests
4. Run `mvn test` to ensure all tests pass
5. Submit a pull request

## License

[Apache License, version 2.0](https://github.com/kunterbunt2/project-hub/blob/main/LICENSE)


## 🙏 Acknowledgments

- [Spring AI](https://docs.spring.io/spring-ai/reference/) - AI integration framework
- [Ollama](https://ollama.ai/) - Local LLM runtime
- [Meta Llama](https://llama.meta.com/) - Base language model
- [Spring Boot](https://spring.io/projects/spring-boot) - Application framework

---

**Note**: This setup runs entirely offline after the initial model download, making it perfect for secure environments or areas with limited internet connectivity.

