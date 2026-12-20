FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
COPY target/spring-mysql-k8s-1.0.jar app.jar
ENTRYPOINT ["java","-jar","/app/app.jar"]
