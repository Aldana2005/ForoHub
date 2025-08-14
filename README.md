# ForoHub 🧠💬

**ForoHub** es una aplicación backend desarrollada con **Spring Boot**, enfocada en la gestión de tópicos de discusión. Implementa endpoints RESTful, autenticación robusta con JWT, paginación, filtros dinámicos y requisitos institucionales como la matriz ITA y buenas prácticas de transparencia.

---

## 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security + JWT
- MySQL / PostgreSQL
- Flyway (migraciones)
- Maven
- Postman / Workbench
- Trello (gestión de tareas)

---

## 📦 Funcionalidades principales

### 🔐 Autenticación

- `POST /login`: Autenticación de usuario y generación de token JWT
- `POST /registro`: Registro de nuevos usuarios con validaciones

### 📚 Gestión de tópicos

- `GET /topicos`: Listado paginado, ordenado y filtrado
- `GET /topicos/{id}`: Detalle de un tópico específico
- `POST /topicos`: Creación de nuevos tópicos
- `PUT /topicos/{id}`: Actualización de contenido
- `DELETE /topicos/{id}`: Eliminación lógica

---



