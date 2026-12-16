# Runtime image for the Java 25 To-Do List application
FROM eclipse-temurin:25-jre

WORKDIR /app

COPY target/todo-list-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
