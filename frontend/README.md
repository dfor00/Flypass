# 🌐 Frontend — Flypass Banking App

> � Ver enunciado completo de la prueba técnica en el [README principal](../README.md).

Aplicación web construida con **Angular 17** · **Angular Material** · **TypeScript**

> ⚠️ El backend debe estar corriendo antes de iniciar el frontend. Por defecto se espera en `http://localhost:8080`. Si configuraste otro puerto en el backend, actualiza la URL base en `src/environments/environment.ts`.

---

## 📋 Requisitos previos

| Herramienta | Versión mínima |
|---|---|
| Node.js | 18+ |
| npm | 9+ |
| Angular CLI | 17+ |

Instalar Angular CLI globalmente (si no lo tienes):

```bash
npm install -g @angular/cli
```

---

## ▶️ Correr la aplicación

```bash
# 1. Instalar dependencias (solo la primera vez)
npm install

# 2. Iniciar el servidor de desarrollo
ng serve
```

✅ Aplicación disponible en: **http://localhost:4200**

---

## 🏗️ Compilar para producción

```bash
ng build
```

Los archivos compilados quedan en la carpeta `dist/`.

---

## 📁 Estructura

```
src/app/
├── pages/
│   └── clients/          # Página principal de clientes
│       ├── clients.page.ts
│       ├── clients.page.html
│       └── clients.page.css
├── components/
│   ├── client-form/      # Formulario crear/editar cliente
│   ├── client-table/     # Tabla de clientes
│   ├── account-list/     # Lista de cuentas
│   └── transaction-form/ # Formulario de transacciones
└── services/
    ├── client.service.ts  # HTTP clientes
    └── account.service.ts # HTTP cuentas y transacciones
```

---

## ✨ Funcionalidades

- 📋 Listar, crear, editar y eliminar clientes
- 🏦 Crear cuentas de ahorro o corriente vinculadas a un cliente
- 💸 Registrar consignaciones y retiros
- 📊 Ver últimos movimientos por cuenta
- ✅ Validaciones en formularios (edad mínima, campos requeridos)
- ⚠️ Mensajes de error del backend mostrados al usuario

