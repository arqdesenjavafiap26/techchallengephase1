
# User Management — Tech Challenge Phase 1

Backend for a shared restaurant management system (FIAP, Postgraduate Program in Java Architecture and Development, Phase 1). 

This first delivery covers user registration and authentication for customers and restaurant owners.

> **Status:** In development. The sections describe the planned behavior and will be updated as features are implemented and delivered.

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [API Documentation (Swagger)](#api-documentation-swagger)
- [Repository Structure](#repository-structure)
- [Technical Documentation](#technical-documentation)
- [Contributing](#contributing)
- [Team Members](#team-members)
- [License](#license)

## Overview

A group of restaurants in the region has decided to build a single, shared management system rather than having each restaurant pay for its own software solution.

The project will be delivered in phases. In this phase, the focus is on the **user management** foundation: user registration, maintenance, retrieval, and login validation, with passwords securely hashed and standardized error handling.

## Prerequisites

To run the application with Docker (recommended):

- [Docker 24](https://docs.docker.com/get-docker/) or later
- Docker Compose v2 (`docker compose` command)

To develop locally without Docker:

- [JDK 21](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html)
- [PostgreSQL 16](https://www.postgresql.org/download/) or later, accessible locally
- Maven is not required: use the included wrapper (./mvnw)

## Contributing

Read [CONTRIBUTING.md](CONTRIBUTING.md) before your first commit. Summary: create `feature/...` branches from `main`, follow the [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/) specification, and submit a Pull Request for review by another team member.

## Team Members

| Name | RM | GitHub |
|---|---|---|
| Lucas Monti | 378346 | [@lucaspaulamonti](https://github.com/lucaspaulamonti) |
| Felipe Bazan | 378147 | [@FelipeBNascimento](https://github.com/FelipeBNascimento) |
| Alexsandro Amâncio | 378634 | [@AlexsandroAmancio85](https://github.com/AlexsandroAmancio85) |
| Matheus Cooper | 377253 | [@matheuscooper](https://github.com/matheuscooper) |

## License

Distributed under the MIT License. See [LICENSE](LICENSE).
