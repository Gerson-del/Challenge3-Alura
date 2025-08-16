# ForoHub API

API REST para un sistema de foros académicos desarrollada con Spring Boot.

## Requisitos

- Java 17+
- Maven 4+
- MySQL 8+

## Configuración

1. Clonar el repositorio
2. Crear una base de datos MySQL llamada `forohub`
3. Configurar las credenciales en `application.properties`
4. Ejecutar las migraciones con Flyway

## Endpoints

### Autenticación
- `POST /auth/login` - Iniciar sesión y obtener token JWT

### Tópicos
- `POST /topicos` - Crear un nuevo tópico
- `GET /topicos` - Listar todos los tópicos (paginados)
- `GET /topicos/{id}` - Obtener detalles de un tópico
- `PUT /topicos/{id}` - Actualizar un tópico
- `DELETE /topicos/{id}` - Eliminar un tópico

## Ejecución

```bash
mvn spring-boot:run