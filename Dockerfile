FROM openjdk:21-jdk-slim

WORKDIR /app

COPY isnov-backend.jar .

ENV SPRINGDOC_SWAGGER_UI_ENABLED=false
ENV LOGGING_LEVEL_ORG_SPRINGFRAMEWORK=INFO

CMD ["java", "-jar", "isnov-backend.jar"]
