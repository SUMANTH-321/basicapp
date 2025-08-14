# Color Microservices (Spring Boot)

Three independent Spring Boot microservices that render a simple color page:

- Blue Service (port 8081): `http://localhost:8081/blue`
- Orange Service (port 8082): `http://localhost:8082/orange`
- Yellow Service (port 8083): `http://localhost:8083/yellow`

## Prerequisites
- Java 17+
- Maven 3.8+

## How to run (any OS)
In three separate terminals run:

```bash
mvn -f blue-service/pom.xml spring-boot:run
mvn -f orange-service/pom.xml spring-boot:run
mvn -f yellow-service/pom.xml spring-boot:run
```

Then open the URLs above in your browser.

## Build JARs
```bash
mvn -f blue-service/pom.xml clean package
mvn -f orange-service/pom.xml clean package
mvn -f yellow-service/pom.xml clean package
```

Run a service JAR (example for blue):
```bash
java -jar blue-service/target/blue-service-0.0.1-SNAPSHOT.jar
```

## Notes
- Each service is a fully independent Maven project with its own `pom.xml` and port.
- No database or external services required.
- making changes to commmit on feature brach.
