#!/usr/bin/env bash
set -e
( cd blue-service && mvn spring-boot:run ) &
( cd orange-service && mvn spring-boot:run ) &
( cd yellow-service && mvn spring-boot:run ) &
echo "All services starting..."
echo "Blue   -> http://localhost:8081/blue"
echo "Orange -> http://localhost:8082/orange"
echo "Yellow -> http://localhost:8083/yellow"
wait
