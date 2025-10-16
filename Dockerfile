#imagen de trabajo
From maven:3.9.11-eclipse-temurin-21

#directorio de trabajo
WORKDIR /app

#copiamos pom y descargamos dependencias
COPY pom.xml .
RUN mvn dependency:go-offline

#copiemaos el codigo fuente 
COPY src ./src

#el nuevo comando para iniciar el app
ENTRYPOINT [ "mvn", "spring-boot:run" ]

