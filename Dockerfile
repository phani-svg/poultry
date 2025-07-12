
FROM openjdk:17
WORKDIR /app
COPY . .
CMD ["java", "-jar", "target/poultry-backend-1.0.0.jar"]
