FROM amazoncorretto:17-alpine3.21

WORKDIR /app
COPY app.jar .
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
# classification-service