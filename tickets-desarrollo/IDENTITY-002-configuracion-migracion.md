# IDENTITY-002 - Configuracion base y migracion Flyway

## Objetivo

Configurar la aplicacion para PostgreSQL, JPA y Flyway, y crear el esquema inicial de base de datos para personas, usuarios, roles y asignaciones.

## Archivos creados o modificados

- `identity-service/src/main/resources/application.yaml`
- `identity-service/src/main/resources/db/migration/V1__create_identity_tables.sql`

## Modificaciones realizadas

En `application.yaml`:

- Se agrego configuracion de datasource PostgreSQL.
- Se definieron variables de entorno para `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` y `SERVER_PORT`.
- Se configuro JPA con `ddl-auto=validate`.
- Se desactivo `open-in-view`.
- Se habilito SQL visible y formato SQL para desarrollo.
- Se configuro la zona horaria `America/Guayaquil`.
- Se habilito Flyway en `classpath:db/migration`.
- Se configuro Swagger UI en `/swagger-ui.html`.

En `V1__create_identity_tables.sql`:

- Se creo extension `pgcrypto` para UUID.
- Se creo tabla `persons`.
- Se creo tabla `users`.
- Se creo tabla `roles`.
- Se creo tabla `user_role`.
- Se agregaron claves primarias, claves foraneas, restricciones `unique`, defaults e indices.

## Logica implementada

Flyway queda como fuente de verdad del esquema. JPA no crea ni modifica tablas automaticamente; solo valida que las entidades coincidan con la base de datos. Esto reduce sorpresas en ambientes productivos.

La tabla `users` usa `id_person` como clave primaria y tambien como clave foranea hacia `persons(id)`, cumpliendo el modelo de usuario asociado uno a uno con persona.

La tabla `user_role` usa clave primaria compuesta por `id_user` e `id_role`, evitando duplicar asignaciones.

## Principios SOLID aplicados

- **Single Responsibility Principle:** la migracion se encarga solo del esquema de base de datos.
- **Open/Closed Principle:** el esquema permite agregar nuevos roles sin modificar la logica principal.

## Criterios de aceptacion

- Flyway crea las tablas requeridas.
- Las tablas usan UUID.
- Existen constraints para duplicados.
- Existe soft delete mediante campo `active`.
- Las fechas `created_at`, `updated_at` y `assigned_at` tienen defaults.

## Resultado esperado

Base de datos PostgreSQL preparada para persistir personas, usuarios, roles y asignaciones de rol.
