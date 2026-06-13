###
### Java version: 17
### Build Tool: Maven

## Setup Application environment
### Configure application.properties
    spring.application.name=PayFlow
    server.port=8080
    
    spring.datasource.url=jdbc:h2:mem:{db_name}
    spring.datasource.driver-class-name=org.h2.Driver
    spring.datasource.username={username}
    spring.datasource.password={password}
    
    spring.h2.console.enabled=true
    spring.h2.console.path=/h2-console
    
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true

### Build the Application
    Compile the source code, download external dependencies (including the validation engine), and package it into a runnable JAR file:
    mvnw.cmd clean package -DskipTests
    
## Run the Application
    ./mvnw spring-boot:run

## Or running the standalone JAR execution
    java -jar target/PayFlow-0.0.1-SNAPSHOT.jar

    The server will boot up and bind to port 8080 by default (http://localhost:8080).
###
