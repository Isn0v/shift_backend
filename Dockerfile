FROM openjdk:21-jdk-slim

WORKDIR /app

COPY ./build/libs/shift_backend-0.0.1-SNAPSHOT.jar shift_backend.jar

ENV SPRINGDOC_SWAGGER_UI_ENABLED=false

CMD ["java", "-jar", "shift_backend.jar"]
