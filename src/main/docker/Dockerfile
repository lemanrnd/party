# syntax=docker/dockerfile:experimental

FROM maven:3.8.6-jdk-8 AS builder

COPY . /src

WORKDIR /src

RUN --mount=type=cache,target=/root/.m2 \
    --mount=type=secret,id=mvn_settings,target=/root/.m2/settings.xml \
    mvn clean install -DskipTests

FROM adoptopenjdk/openjdk8:alpine-jre

WORKDIR /app

RUN addgroup --system javauser && adduser -S -s /bin/false -G javauser javauser

COPY --from=builder /src/target/*.jar /app/app.jar

RUN chown -R javauser:javauser /app

ENV SERVER_PORT=8080

USER javauser

EXPOSE $SERVER_PORT

ENTRYPOINT [ "java", "-jar", "/app/app.jar" ]
