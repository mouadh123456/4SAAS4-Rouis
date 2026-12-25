# Le JAR est construit avant par Maven (etape "Package" du pipeline)
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/backend-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
