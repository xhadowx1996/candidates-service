FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder
WORKDIR /app
COPY . .
RUN mvn -q -DskipTests clean package


FROM eclipse-temurin:17-jdk-alpine
COPY --from=builder /app/target/*.jar /app.jar
EXPOSE 8080
CMD ["sh","-c","java -Dserver.port=${PORT} -jar /app.jar"]
