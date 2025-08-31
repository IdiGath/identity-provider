FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /identity-provider
COPY pom.xml .
# Download Dependencies
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn package -DskipTests -Dskip.generate-init=true

# Create Runtime Environment 
FROM eclipse-temurin:21-jre
WORKDIR /identity-provider
# Remove .env and keys copy for prod
COPY .env . 
COPY private.pem . 
COPY public.pem . 
COPY --from=build /identity-provider/target/*.jar identity-provider.jar
EXPOSE 8080

ENTRYPOINT ["java", "-jar", "identity-provider.jar"]
