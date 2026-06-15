# IDENTITY-007 - Controladores REST y manejo de errores

## Objetivo

Exponer endpoints REST claros y centralizar el manejo de errores para entregar respuestas HTTP correctas.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/controller/PersonUserController.java`
- `identity-service/src/main/java/com/parking/identity/controller/RoleController.java`
- `identity-service/src/main/java/com/parking/identity/controller/UserRoleController.java`
- `identity-service/src/main/java/com/parking/identity/exception/GlobalExceptionHandler.java`
- `identity-service/src/main/java/com/parking/identity/exception/ErrorResponse.java`
- `identity-service/src/main/java/com/parking/identity/exception/ResourceNotFoundException.java`
- `identity-service/src/main/java/com/parking/identity/exception/DuplicateResourceException.java`
- `identity-service/src/main/java/com/parking/identity/exception/BadRequestException.java`

## Codigo y logica implementada

`PersonUserController`:

- `POST /api/person-users`
- `GET /api/person-users`
- `GET /api/person-users/{id}`
- `PUT /api/person-users/{id}`
- `PATCH /api/person-users/{id}/status`

`RoleController`:

- `POST /api/roles`
- `GET /api/roles`
- `GET /api/roles/{id}`
- `PUT /api/roles/{id}`
- `PATCH /api/roles/{id}/status`

`UserRoleController`:

- `POST /api/users/{userId}/roles`
- `GET /api/users/{userId}/roles`
- `PATCH /api/users/{userId}/roles/{roleId}/status`

`GlobalExceptionHandler`:

- `ResourceNotFoundException` devuelve `404 Not Found`.
- `DuplicateResourceException` devuelve `409 Conflict`.
- `BadRequestException` devuelve `400 Bad Request`.
- `MethodArgumentNotValidException` devuelve `400 Bad Request` con errores por campo.
- Errores inesperados devuelven `500 Internal Server Error`.

## Principios SOLID aplicados

- **Single Responsibility Principle:** controladores solo reciben HTTP y delegan a servicios.
- **Single Responsibility Principle:** excepciones se centralizan en un handler.
- **Dependency Inversion Principle:** controladores dependen de interfaces de servicio.

## Criterios de aceptacion

- Creaciones devuelven `201 Created`.
- Consultas y actualizaciones devuelven `200 OK`.
- Validaciones invalidas devuelven `400`.
- Recursos inexistentes devuelven `404`.
- Duplicados devuelven `409`.

## Resultado esperado

API REST consistente, delgada y con manejo de errores predecible.
