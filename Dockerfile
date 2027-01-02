FROM maven:3.9-eclipse-temurin-21 AS build
# Bibliothèque nécessaire à Node, que Maven lance pour générer le CSS.
RUN apt-get update && apt-get install -y --no-install-recommends libatomic1 && rm -rf /var/lib/apt/lists/*
WORKDIR /app
COPY pom.xml package.json package-lock.json ./
COPY src src
# Les tests ont besoin de Docker (Testcontainers) : ils se lancent avec ./mvnw test, pas ici.
RUN --mount=type=cache,target=/root/.m2 --mount=type=cache,target=/app/node --mount=type=cache,target=/root/.npm \
    mvn -B -q package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/clubs-events-*.jar app.jar
USER 1000
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
