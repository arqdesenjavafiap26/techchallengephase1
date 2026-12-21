# Stage 1: build com Maven
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -q dependency:go-offline
COPY src ./src
RUN mvn -q package -DskipTests \
    && find target -name '*.jar' ! -name 'original-*' -exec cp {} /app/app.jar \;

# Stage 2: runtime enxuto, sem Maven nem fontes
FROM eclipse-temurin:21-jre
WORKDIR /app

# curl é necessário para o HEALTHCHECK
RUN apt-get update \
    && apt-get install -y --no-install-recommends curl \
    && rm -rf /var/lib/apt/lists/*

# Usuário não-root
RUN groupadd --system app && useradd --system --gid app --uid 1001 app

COPY --from=build /app/app.jar app.jar
USER app

EXPOSE 8080

HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
  CMD curl -fs http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]