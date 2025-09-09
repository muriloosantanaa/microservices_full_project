# Microservices Project: Storefront & Warehouse

Este projeto implementa uma arquitetura simples de microsserviços em **Java com Spring Boot**, utilizando comunicação **síncrona via HTTP** e **assíncrona via RabbitMQ**.

## 🚀 Serviços

- **storefront** (porta `8080`)  
  Responsável por criar pedidos.  
  - Recebe requisições HTTP para criar pedidos.  
  - Consulta o `warehouse` via HTTP para reservar estoque.  
  - Publica eventos no RabbitMQ quando o pedido é criado.

- **warehouse** (porta `8081`)  
  Responsável por gerenciar o estoque.  
  - Recebe requisições HTTP para reservar produtos.  
  - Consome eventos de pedidos criados via RabbitMQ.

- **RabbitMQ** (porta `5672`, painel em `15672`)  
  Usado para comunicação assíncrona entre os microsserviços.

- **Postgres** (portas `5433` para warehouse e `5434` para storefront).

## 📦 Subindo a infraestrutura

Antes de rodar os microsserviços, suba o RabbitMQ e os bancos de dados com:

```bash
docker-compose up -d
