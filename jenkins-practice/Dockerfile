# Build the executable JAR with mvn clean package before building this image.
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY target/jenkins-practice-0.0.1-SNAPSHOT.jar app.jar
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
