#FROM maven:3.9.9-eclipse-temurin-21 AS builder
#
#WORKDIR /app
#
#COPY pom.xml .
#
#RUN mvn dependency:go-offline -B
#
#COPY src ./src
#
#RUN mvn clean package
#
#FROM openjdk:21-jdk AS runner
#
#WORKDIR /app
#
#COPY --from=builder /app/target/patient-service-0.0.1-SNAPSHOT.jar ./app.jar
#
#EXPOSE 4000
#
#ENTRYPOINT ["java" , "-jar" , "app.jar"]

# ---------- BUILD ----------
FROM maven:3.9.9-eclipse-temurin-21 AS builder

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests

# ---------- RUN ----------
FROM eclipse-temurin:21-jre AS runner

WORKDIR /app

COPY --from=builder /app/target/patientService-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 4000

ENTRYPOINT ["java", "-jar", "app.jar"]
