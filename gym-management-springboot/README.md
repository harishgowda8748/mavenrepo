# Gym Management (Spring Boot 3, Java 17, Maven) webhook poll scm

Members, trainers, plans, renewals, expiry alerts, payments and revenue.
Layers: controller -> service -> repository (Spring Data JPA) -> database.

## Run (easiest)
    mvn spring-boot:run
Open http://localhost:8080/  (H2 console: /h2-console, JDBC URL jdbc:h2:mem:gymdb, user sa)

## Tests
    mvn test

## Build the WAR
    mvn clean package
Output: target/gym-management.war

Run it directly:      java -jar target/gym-management.war
Or deploy to Tomcat 10.1+ (needs Java 17+): copy the WAR to webapps/, then open
    http://localhost:8080/gym-management/

## MySQL / AWS RDS
    export DB_URL="jdbc:mysql://<host>:3306/gymdb"
    export DB_USER=<user>
    export DB_PASSWORD=<password>
    mvn spring-boot:run -Dspring-boot.run.profiles=mysql
(or: java -jar target/gym-management.war --spring.profiles.active=mysql)

## REST API
    GET    /api/plans
    POST   /api/members                      {name, phone(10 digits), email, plan}
    GET    /api/members
    GET    /api/members/{id}
    GET    /api/members/expiring?days=7
    POST   /api/members/{id}/renew           {plan}
    PUT    /api/members/{id}/trainer/{trainerId}
    DELETE /api/members/{id}
    POST   /api/trainers                     {name, specialization, phone}
    GET    /api/trainers
    DELETE /api/trainers/{id}
    GET    /api/reports/summary
    GET    /api/reports/payments
