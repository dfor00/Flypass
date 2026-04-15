# 🚀 Backend — Flypass Banking Service

> � Ver enunciado completo de la prueba técnica en el [README principal](../README.md).

API REST construida con **Spring Boot 3** · **Java 17** · **PostgreSQL**

---

## 📋 Requisitos previos

| Herramienta | Versión mínima |
|---|---|
| Java JDK | 17 |
| PostgreSQL | 14+ |

---

## 🗄️ Configuración de la base de datos

1. Crea la base de datos en PostgreSQL:

```sql
CREATE DATABASE flypass;
```

2. Verifica las credenciales en `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/flypass
    username: postgres
    password: "Colocar el password de postgres"
```

Las tablas se crean automáticamente al iniciar (`ddl-auto: update`).

---

## ▶️ Correr la aplicación

```bash
.\mvnw spring-boot:run
```

✅ API disponible en: **http://localhost:8080**

---

## 📖 Documentación interactiva (Swagger)

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🧪 Correr los tests

```bash
.\mvnw test
```

Los tests cubren la capa de servicio con **JUnit 5 + Mockito**:

- `ClientServiceTest` — no se permiten menores de edad
- `AccountServiceTest` — saldo inicial negativo en cuenta de ahorro
- `TransactionServiceTest` — retiro que deja saldo negativo en ahorro

---

## 🔌 Endpoints

### Clientes — `/api/clients`

| Método | Ruta | Descripción |
|---|---|---|
| `GET` | `/api/clients` | Listar todos |
| `POST` | `/api/clients` | Crear cliente |
| `GET` | `/api/clients/{id}` | Obtener por ID |
| `PUT` | `/api/clients/{id}` | Actualizar |
| `DELETE` | `/api/clients/{id}` | Eliminar |
| `GET` | `/api/clients/{id}/accounts` | Cuentas del cliente |
| `POST` | `/api/clients/{id}/accounts` | Crear cuenta |

### Cuentas — `/api/accounts`

| Método | Ruta | Descripción |
|---|---|---|
| `GET` | `/api/accounts/{id}` | Obtener cuenta |
| `GET` | `/api/accounts/{id}/balance` | Consultar saldo |
| `GET` | `/api/accounts/{id}/transactions` | Listar movimientos |
| `POST` | `/api/accounts/{id}/transactions` | Registrar transacción |

---

## ⚙️ Reglas de negocio

- ❌ No se permiten clientes **menores de 18 años**
- ❌ No se puede eliminar un cliente con **cuentas vinculadas**
- 🏦 Cuentas de **ahorro** → prefijo `53`, saldo mínimo `$0`
- 🏦 Cuentas **corrientes** → prefijo `33`
- 💸 Retiros en ahorro **no pueden dejar saldo negativo**

---

## 📁 Estructura

```
src/main/java/com/flypass/banking/
├── controller/     # Endpoints REST
├── service/        # Lógica de negocio (interfaces + impl)
│   └── generator/  # Generador de número de cuenta (Strategy)
├── entity/         # Entidades JPA
├── dto/            # Request / Response DTOs
├── repository/     # Acceso a datos Spring Data
├── exception/      # Manejo global de errores (@ControllerAdvice)
└── mapper/         # Conversión entidad ↔ DTO
```
