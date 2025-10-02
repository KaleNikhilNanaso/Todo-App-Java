FROM dvmarques/openjdk-17-jdk-alpine-with-timezone

WORKDIR /app
COPY . .
RUN chmod +x mvnw

# ENTRYPOINT [ "/mvnw", "clean", "install" ]
ENTRYPOINT ["./mvnw", "spring-boot:run"]