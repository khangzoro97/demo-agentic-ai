FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom.xml first for better layer caching
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application
RUN mvn clean package -DskipTests && \
    echo "=== Checking target directory ===" && \
    ls -la /app/target/ && \
    echo "=== Looking for JAR files ===" && \
    find /app/target -name "*.jar" -type f && \
    JAR_COUNT=$(find /app/target -name "*.jar" -type f ! -name "*sources.jar" ! -name "*javadoc.jar" | wc -l) && \
    if [ "$JAR_COUNT" -eq 0 ]; then \
        echo "ERROR: No executable JAR file found!" && \
        exit 1; \
    else \
        echo "Found $JAR_COUNT JAR file(s)"; \
    fi

# Runtime stage
FROM eclipse-temurin:17-jre
WORKDIR /app

# Copy target directory first to inspect
COPY --from=build /app/target /tmp/target

# Find and copy the JAR file
RUN echo "=== Files in target directory ===" && \
    ls -la /tmp/target/ && \
    echo "" && \
    echo "=== Looking for JAR file ===" && \
    if [ -f /tmp/target/todo-backend.jar ]; then \
        echo "Found: todo-backend.jar" && \
        cp /tmp/target/todo-backend.jar /app/app.jar && \
        chmod +r /app/app.jar; \
    else \
        echo "todo-backend.jar not found, searching for other JAR files..." && \
        JAR_FILE=$(ls -1 /tmp/target/*.jar 2>/dev/null | grep -v sources | grep -v javadoc | head -1) && \
        if [ -n "$JAR_FILE" ] && [ -f "$JAR_FILE" ]; then \
            echo "Found: $JAR_FILE" && \
            cp "$JAR_FILE" /app/app.jar && \
            chmod +r /app/app.jar; \
        else \
            echo "ERROR: No JAR file found!" && \
            ls -la /tmp/target/ && \
            exit 1; \
        fi; \
    fi && \
    echo "" && \
    echo "=== Verifying app.jar ===" && \
    ls -lh /app/app.jar && \
    pwd && \
    echo "Current directory contents:" && \
    ls -la /app/ && \
    echo "Testing JAR file access:" && \
    test -f /app/app.jar && echo "JAR file exists" || echo "JAR file does NOT exist" && \
    test -r /app/app.jar && echo "JAR file is readable" || echo "JAR file is NOT readable" && \
    rm -rf /tmp/target

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]

