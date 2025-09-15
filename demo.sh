#!/usr/bin/env bash
set -euo pipefail

ROOT="/Users/AiProjects/Desktop/Projects/rabbitMQ"
MEMBERS_DIR="$ROOT/members-gym-microservice"
ENTRENADORES_DIR="$ROOT/entrenadores-service"
EQUIPOS_DIR="$ROOT/equipos-service"

log() { echo -e "\033[1;32m$*\033[0m"; }

log "1) RabbitMQ up"
cd "$ROOT"
docker compose up -d

log "2) Build "
if [ ! -f "$MEMBERS_DIR/applications/app-service/build/libs/MembersGymMicroservice.jar" ]; then
  (cd "$MEMBERS_DIR" && ./gradlew -x test :app-service:bootJar)
fi
if [ ! -f "$ENTRENADORES_DIR/target/entrenadores-service-0.0.1-SNAPSHOT.jar" ]; then
  (cd "$ENTRENADORES_DIR" && chmod +x mvnw && ./mvnw -q -DskipTests package)
fi
if [ ! -f "$EQUIPOS_DIR/target/equipos-service-0.0.1-SNAPSHOT.jar" ]; then
  (cd "$EQUIPOS_DIR" && chmod +x mvnw && ./mvnw -q -DskipTests package)
fi

log "3)  Ports: 8090, 8086, 8087)"
for p in 8090 8086 8087; do
  pid=$(lsof -ti :$p || true)
  if [ -n "${pid}" ]; then kill -9 $pid || true; fi
done

log "4) Start services"
nohup java -jar "$MEMBERS_DIR/applications/app-service/build/libs/MembersGymMicroservice.jar" --server.port=8090 > /tmp/members.log 2>&1 &
sleep 1
nohup java -jar "$ENTRENADORES_DIR/target/entrenadores-service-0.0.1-SNAPSHOT.jar" --server.port=8086 > /tmp/entrenadores.log 2>&1 &
sleep 1
nohup java -jar "$EQUIPOS_DIR/target/equipos-service-0.0.1-SNAPSHOT.jar" --server.port=8087 > /tmp/equipos.log 2>&1 &

log "5) Readiness"
tries=0
until curl -s http://localhost:8090/actuator/health >/dev/null 2>&1; do
  tries=$((tries+1)); [ $tries -gt 60 ] && { echo "members no arrancó"; exit 1; }
  sleep 0.5
done
sleep 1

log "6) Demo: crear miembro (publica notificación)"
CREATED=$(curl -s -X POST http://localhost:8090/api/v1/miembro -H 'Content-Type: application/json' -d '{"nombre":"Demo User","email":"demo@example.com"}')
echo "$CREATED" | sed 's/.*/CREADO -> &/'
sleep 2

log "   Último log de entrenadores (notificación recibida):"
tail -n 5 /tmp/entrenadores.log || true

log "7) Demo: pago fallido -> DLQ"
curl -s -X POST http://localhost:8090/api/v1/pagos -H 'Content-Type: application/json' -d '{"miembroId":"demo","monto":-5}' >/dev/null
sleep 3
log "   Mensajes en pagos-dlq (mgmt API):"
curl -s -u guest:guest http://localhost:15672/api/queues/%2F/pagos-dlq | (command -v jq >/dev/null 2>&1 && jq '.messages' || cat)

log "   Contenido de pagos-dlq (sin consumir, requeue=true):"
curl -s -u guest:guest -H 'Content-Type: application/json' \
  -X POST http://localhost:15672/api/queues/%2F/pagos-dlq/get \
  -d '{"count":5,"ackmode":"ack_requeue_true","encoding":"auto"}' \
  | (command -v jq >/dev/null 2>&1 && jq -c '.[] | {routing_key, payload, properties: {content_type}}' || cat)

log "9) Demo: pago exitoso"
curl -s -X POST http://localhost:8090/api/v1/pagos -H 'Content-Type: application/json' -d '{"miembroId":"demo","monto":99.9}' >/dev/null
sleep 2
log "   Ver logs de pago OK (members):"
tail -n 5 /tmp/members.log || true

log "8) Listo. UIs:"
echo " - Members:   http://localhost:8090"
echo " - Entrenad.: http://localhost:8086"
echo " - Equipos:   http://localhost:8087"
echo " - RabbitMQ:  http://localhost:15672 (guest/guest)"


