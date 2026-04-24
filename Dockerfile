FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY Main.jar .
CMD ["java", "-jar", "Main.jar"]