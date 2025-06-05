FROM openjdk:17-jdk
WORKDIR /app
COPY build/libs/OrderManager-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
# - создать свой контейнер с приложением и закинуть в dockerhub, чтобы кубер мог им пользоваться