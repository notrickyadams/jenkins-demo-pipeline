# Multi-stage build: keeps the final image small by not shipping Maven/JDK build tools
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

# Final stage: only the JRE + the built jar, nothing else
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/jenkins-demo-pipeline.jar app.jar

CMD ["java", "-jar", "app.jar"]
