@echo off
start cmd /k "cd /d blue-service && mvn spring-boot:run"
start cmd /k "cd /d orange-service && mvn spring-boot:run"
start cmd /k "cd /d yellow-service && mvn spring-boot:run"
echo All services starting...
echo Blue   -> http://localhost:8081/blue
echo Orange -> http://localhost:8082/orange
echo Yellow -> http://localhost:8083/yellow
