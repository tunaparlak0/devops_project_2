# Java 21 çalışma ortamını kullan
FROM eclipse-temurin:21-jdk-jammy

# Uygulama dizinini oluştur
WORKDIR /app

# Gradle ile build edilen jar dosyasını konteynere kopyala [cite: 5]
COPY build/libs/*.jar app.jar

# Uygulamayı çalıştır [cite: 18, 26]
ENTRYPOINT ["java", "-jar", "app.jar"]