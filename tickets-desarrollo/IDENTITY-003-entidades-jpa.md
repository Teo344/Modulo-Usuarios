# IDENTITY-003 - Entidades JPA y modelo de persistencia

## Objetivo

Crear las entidades JPA que representan el modelo relacional definido para PostgreSQL.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/common/Auditable.java`
- `identity-service/src/main/java/com/parking/identity/common/ApiResponse.java`
- `identity-service/src/main/java/com/parking/identity/entity/Person.java`
- `identity-service/src/main/java/com/parking/identity/entity/User.java`
- `identity-service/src/main/java/com/parking/identity/entity/Role.java`
- `identity-service/src/main/java/com/parking/identity/entity/UserRole.java`
- `identity-service/src/main/java/com/parking/identity/entity/UserRoleId.java`

## Codigo y logica implementada

`Auditable`:

- Clase base con `active`, `createdAt` y `updatedAt`.
- Usa `@PrePersist` para inicializar fechas y estado activo.
- Usa `@PreUpdate` para actualizar `updatedAt`.

`Person`:

- Mapea la tabla `persons`.
- Usa UUID como identificador.
- Define restricciones de longitud y unicidad en `dni` y `email`.
- Tiene relacion `@OneToOne` con `User`.

`User`:

- Mapea la tabla `users`.
- Usa `idPerson` como PK.
- Usa `@MapsId` para compartir el identificador con `Person`.
- Guarda `passwordHash`, no password plano.
- Tiene relacion con `UserRole`.

`Role`:

- Mapea la tabla `roles`.
- Usa UUID como identificador.
- Mantiene `name`, `description`, `active` y auditoria.

`UserRoleId`:

- Implementa clave compuesta embebible con `userId` y `roleId`.

`UserRole`:

- Mapea la tabla `user_role`.
- Usa `@EmbeddedId`.
- Usa `@MapsId` para relacionar usuario y rol.
- Maneja `active`, `assignedAt` y `updatedAt`.

## Principios SOLID aplicados

- **Single Responsibility Principle:** cada entidad representa una tabla concreta.
- **Open/Closed Principle:** las entidades permiten extender relaciones futuras sin cambiar controladores o servicios.

## Criterios de aceptacion

- Las entidades corresponden al esquema Flyway.
- `User` comparte PK con `Person`.
- `UserRole` usa clave compuesta.
- Las fechas y estado se manejan automaticamente.

## Resultado esperado

Modelo JPA coherente con la base de datos y listo para ser usado por repositorios y servicios.
