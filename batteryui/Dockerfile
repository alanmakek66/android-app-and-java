# 階段 1：建置應用程式
FROM maven:3.8.6-amazoncorretto-17 AS build
COPY . /app
WORKDIR /app
RUN mvn clean package -DskipTests

# 階段 2：執行應用程式
FROM amazoncorretto:17-alpine-jdk
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]