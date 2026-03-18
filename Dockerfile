# 1. Build mərhələsi: Gradle və JDK 25 konteyner daxilində işləyir
FROM eclipse-temurin:25-jdk-alpine AS build
WORKDIR /app

# Gradle fayllarını kopyalayırıq
COPY gradlew .
COPY gradle gradle
COPY build.gradle .
COPY settings.gradle .
COPY src src

# İcra icazəsi veririk və layihəni build edirik (Lokal Java lazım deyil)
RUN chmod +x gradlew
RUN ./gradlew clean build -x test

# 2. Run mərhələsi: Yalnız yüngül JRE ilə tətbiqi işə salırıq
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]