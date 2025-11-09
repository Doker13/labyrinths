ARG RUNTIME_IMAGE=eclipse-temurin:24-jre

FROM ${RUNTIME_IMAGE}

WORKDIR /app
USER nobody
COPY target/app.jar .

ENTRYPOINT ["java", "-cp", "app.jar", "academy.Application"]
