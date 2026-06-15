# IDENTITY-005 - Repositorios y mappers

## Objetivo

Crear acceso a datos con Spring Data JPA y transformar entidades a DTOs sin mezclar responsabilidades.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/repository/PersonRepository.java`
- `identity-service/src/main/java/com/parking/identity/repository/UserRepository.java`
- `identity-service/src/main/java/com/parking/identity/repository/RoleRepository.java`
- `identity-service/src/main/java/com/parking/identity/repository/UserRoleRepository.java`
- `identity-service/src/main/java/com/parking/identity/mapper/PersonMapper.java`
- `identity-service/src/main/java/com/parking/identity/mapper/UserMapper.java`
- `identity-service/src/main/java/com/parking/identity/mapper/RoleMapper.java`

## Codigo y logica implementada

Repositorios:

- `PersonRepository` valida duplicados de `dni` y `email`.
- `PersonRepository` usa `@EntityGraph(attributePaths = "user")` para cargar persona con usuario.
- `UserRepository` valida duplicados de `username`.
- `UserRepository` usa `@EntityGraph(attributePaths = "userRoles.role")` para cargar roles del usuario.
- `RoleRepository` valida duplicados de nombre ignorando mayusculas/minusculas.
- `UserRoleRepository` consulta asignaciones por usuario.

Mappers:

- `PersonMapper` convierte `PersonRequest` a `Person` y `Person` a `PersonResponse`.
- `RoleMapper` convierte `CreateRoleRequest` a `Role` y `Role` a `RoleResponse`.
- `UserMapper` construye `UserResponse` sin exponer `passwordHash`.

## Principios SOLID aplicados

- **Single Responsibility Principle:** repositorios solo acceden a datos; mappers solo transforman objetos.
- **Dependency Inversion Principle:** servicios dependen de interfaces de repositorio y componentes mapper.
- **Open/Closed Principle:** se pueden extender respuestas agregando campos al mapper sin cambiar controladores.

## Criterios de aceptacion

- Existen consultas para validar duplicados.
- Los mappers no contienen logica de negocio.
- Las respuestas no exponen password.

## Resultado esperado

Capa de persistencia y transformacion lista para ser usada por servicios.
