# SAGA-Choreography

## Application overview

This project demonstrates the Saga choreography pattern using two Spring Boot
services. The Order Service accepts orders and publishes events; the Payment
Service consumes order events, processes or cancels payments, and publishes
payment events. The services communicate asynchronously through Kafka topics
`order-event` and `payment-event`, and use PostgreSQL for persistence.

| Service | Port | Responsibility |
| --- | ---: | --- |
| Order Service | 8081 | Creates orders and handles payment status updates |
| Payment Service | 8082 | Processes or cancels payments and publishes payment results |

## Start Kafka

Start the single-node Kafka broker used by the services with Docker Compose:

```shell
docker compose up -d kafka
```

The broker is available at `localhost:9092`, which is the default address used
by the Spring Cloud Stream Kafka binder. Stop it with:

```shell
docker compose down
```

## Explore Kafka topics

List the topics:

```shell
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 --list
```

Read all existing messages from the `order-event` topic:

```shell
docker compose exec kafka /opt/kafka/bin/kafka-console-consumer.sh --bootstrap-server localhost:9092 --topic order-event --from-beginning
```

Press `Ctrl+C` to stop the consumer. To read payment events, replace
`order-event` with `payment-event`.

Example `order-event` messages:

```json
{"orderRequestDto":{"userId":103,"productId":33,"amount":4000,"orderId":1},"orderStatus":"ORDER_CREATED","date":"2026-12-28T07:51:53.997Z","eventDate":"2026-12-28T07:51:53.997Z","eventId":"cd57f593-0349-49df-8e64-7de8e5d97d69"}
{"orderRequestDto":{"userId":103,"productId":12,"amount":800,"orderId":2},"orderStatus":"ORDER_CREATED","date":"2026-12-28T07:55:00.971Z","eventDate":"2026-12-28T07:55:00.971Z","eventId":"f0f3343f-1b1f-4efd-8dfe-1d0b7fd13fa9"}
{"orderRequestDto":{"userId":103,"productId":12,"amount":800,"orderId":2},"orderStatus":"ORDER_CANCELLED","date":"2026-12-28T07:55:01.186Z","eventDate":"2026-12-28T07:55:01.186Z","eventId":"772e08e7-eb80-41c8-ae31-2b23143faf20"}
```