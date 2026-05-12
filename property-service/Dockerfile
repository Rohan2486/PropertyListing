FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app
COPY . .
RUN apk add --no-cache maven && mvn -pl property-service -am clean package -DskipTests

FROM eclipse-temurin:17-jre-alpine
COPY --from=build /app/property-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
