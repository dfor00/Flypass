# 🏦 Prueba Técnica — Desarrollador Fullstack · Flypass

## Mini Sistema Financiero

> Para instrucciones de instalación y ejecución ver:
> - 📦 [Backend — README](./backend/README.md)
> - 🌐 [Frontend — README](./frontend/README.md)

---

## Contexto

Construir una aplicación web básica para gestionar clientes y sus cuentas bancarias.

---

## Lo que se debe entregar

### Backend (Java / Spring Boot)

**Clientes:**
- Campos: nombre, apellido, tipo y número de identificación, correo, fecha de nacimiento
- No permitir menores de edad
- No permitir eliminar si tiene cuentas vinculadas
- Fechas de creación y modificación automáticas
- Endpoints: crear, listar, obtener por ID, actualizar, eliminar

**Cuentas:**
- Solo dos tipos: ahorro (`53XXXXXXXX`) o corriente (`33XXXXXXXX`)
- Número de cuenta de 10 dígitos, autogenerado y único
- Estado inicial: activa
- Saldo mínimo $0 en cuentas de ahorro
- Endpoints: crear vinculada a un cliente, listar por cliente, consultar saldo

**Transacciones:**
- Consignación y Retiro sobre una cuenta
- Cada transacción actualiza el saldo
- Endpoint: registrar transacción, listar movimientos de una cuenta

**Técnico:**
- Spring Boot 3.x + Spring Data JPA
- PostgreSQL o MySQL
- DTOs separados de entidades
- Manejo global de errores (`@ControllerAdvice`)
- Mínimo 3 tests unitarios en capa Service

---

### Frontend (React o Angular)

**2 vistas mínimas:**
1. **Clientes** — tabla con listado, formulario para crear y editar, botón eliminar con confirmación
2. **Detalle de cliente** — datos del cliente + lista de sus cuentas + formulario para consignar o retirar + últimos 5 movimientos

**Técnico:**
- Servicio HTTP separado de los componentes
- Validaciones visibles en formularios (edad, correo)
- Mensaje de error visible cuando el backend falla
- Sin recarga de página para reflejar cambios

---

## Entregables

- Repositorio GitHub con commits progresivos
- README con pasos para correr backend y frontend
- Colección Postman o Swagger para probar la API

---

## Criterios de Evaluación

- Funcionamiento correcto end-to-end (backend + frontend integrados)
- Calidad y estructura del código (capas, separación de responsabilidades) y calidad de pruebas unitarias (backend)
- Validaciones y manejo de errores (backend + frontend)
- Experiencia de usuario y calidad de la UI
- Uso correcto de patrones (GOF en backend, componentes/servicios en FE)
- Documentación, commits y claridad del README
