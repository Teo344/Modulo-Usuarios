# IDENTITY-019 - Desactivacion logica de usuario y roles asociados

## Objetivo

Implementar la regla de negocio que permite desactivar una persona y su usuario sin borrar datos fisicamente, desactivando tambien las asignaciones activas de roles y conservando el historial del sistema.

## Archivos modificados

- `identity-service/src/main/java/com/parking/identity/service/PersonUserService.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/PersonUserServiceImpl.java`
- `identity-service/src/main/java/com/parking/identity/service/UserRoleService.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/UserRoleServiceImpl.java`
- `identity-service/src/main/java/com/parking/identity/repository/UserRoleRepository.java`
- `tickets-desarrollo/README.md`
- `tickets-desarrollo/IDENTITY-006-servicios-logica.md`
- `tickets-desarrollo/IDENTITY-019-desactivacion-logica-usuario-roles.md`

## Codigo y logica implementada

### Desactivacion desde `PATCH /api/person-users/{id}/status`

En `PersonUserServiceImpl.changeStatus` se agrego la regla:

- Buscar persona por UUID.
- Validar que exista usuario asociado.
- Cambiar `persons.active`.
- Cambiar `users.active`.
- Si `active=false`, llamar a `UserRoleService.deactivateActiveAssignments(userId)`.
- Si `active=true`, reactivar solo persona y usuario.
- No reactivar roles automaticamente.
- Mantener la operacion dentro de `@Transactional`.

Con esto, si falla la desactivacion de asignaciones de roles, tambien se revierte el cambio de persona y usuario.

### Desactivacion de asignaciones activas

En `UserRoleService` se agrego:

```java
void deactivateActiveAssignments(UUID userId);
```

En `UserRoleServiceImpl.deactivateActiveAssignments`:

- Se valida que el usuario exista.
- Se buscan asignaciones activas del usuario.
- Se cambia `active=false` en cada asignacion.
- Se guarda con `saveAll`.
- La entidad `UserRole` actualiza `updatedAt` mediante `@PreUpdate`.

### Bloqueo de asignacion a usuarios inactivos

En `UserRoleServiceImpl.assignRoles`:

- Se valida que el usuario exista.
- Se valida que `users.active=true`.
- Si el usuario esta inactivo, se lanza `BadRequestException`.
- Se mantiene la validacion existente de rol activo.

### Bloqueo de asignacion de roles inactivos

En `UserRoleServiceImpl.assignRole`:

- Se busca el rol.
- Se valida que `roles.active=true`.
- Si el rol esta inactivo, se lanza `BadRequestException`.

### Reactivacion manual de una asignacion

En `PATCH /api/users/{userId}/roles/{roleId}/status`:

- Si `active=false`, se desactiva la asignacion sin borrar registros.
- Si `active=true`, se valida que el usuario este activo.
- Si `active=true`, se valida que el rol este activo.
- Solo entonces se reactiva la asignacion.

### Consultas operativas de roles

En `UserRoleRepository` se agrego:

```java
List<UserRole> findByUser_IdPersonAndActiveTrue(UUID userId);
```

`UserRoleServiceImpl.findRolesByUser` ahora devuelve por defecto solo asignaciones activas con roles activos.

En `PersonUserServiceImpl.toResponse` tambien se filtran las asignaciones activas y roles activos para respuestas operativas.

## Actividades realizadas

1. Validar existencia de persona.
2. Validar existencia del usuario asociado.
3. Cambiar `active=false` en persona cuando corresponde.
4. Cambiar `active=false` en usuario.
5. Buscar roles activos asignados al usuario.
6. Cambiar `active=false` en asignaciones de `user_role`.
7. Actualizar `updated_at` mediante callbacks JPA.
8. Mantener `@Transactional` en operaciones de cambio de estado.
9. Evitar borrado fisico.
10. Documentar comportamiento por ticket.
11. Compilar el proyecto para validar integracion.

## Criterios de aceptacion

- Al desactivar una persona, tambien se desactiva su usuario.
- Al desactivar un usuario, se desactivan sus asignaciones activas de roles.
- No se elimina ningun registro fisico.
- Las asignaciones quedan con `active=false`.
- Un usuario inactivo no puede recibir roles.
- Un rol inactivo no puede ser asignado.
- Al reactivar usuario, los roles no se reactivan automaticamente.
- Para recuperar roles se usa `POST /api/users/{userId}/roles` o `PATCH /api/users/{userId}/roles/{roleId}/status`.
- La operacion es transaccional.
- La logica esta en servicios, no en controladores.

## Principios SOLID aplicados

- **Single Responsibility Principle:** `PersonUserServiceImpl` gestiona el estado de persona/usuario y delega las asignaciones a `UserRoleService`.
- **Single Responsibility Principle:** `UserRoleServiceImpl` gestiona exclusivamente reglas de asignacion, desactivacion y reactivacion de roles de usuario.
- **Open/Closed Principle:** la politica de desactivacion se agrego extendiendo servicios y repositorios, sin mover logica a controladores ni cambiar el contrato principal de entidades.

## Analisis final de la regla de negocio

1. **Se elimina fisicamente algun dato?**  
   No. La regla usa desactivacion logica mediante `active=false`.

2. **Que tablas se actualizan al desactivar un usuario?**  
   Se actualizan `persons`, `users` y `user_role` cuando la desactivacion nace desde `PATCH /api/person-users/{id}/status`.

3. **Que ocurre con los roles asignados?**  
   Las asignaciones activas en `user_role` pasan a `active=false`. Los registros de `roles` no se modifican.

4. **Que ocurre si luego se reactiva el usuario?**  
   Se reactiva la persona y el usuario, pero las asignaciones de roles no se reactivan automaticamente.

5. **Puede un usuario inactivo recibir roles?**  
   No. `UserRoleServiceImpl.assignRoles` lo rechaza con `BadRequestException`.

6. **Puede asignarse un rol inactivo?**  
   No. `UserRoleServiceImpl` valida que el rol este activo antes de asignarlo o reactivar la asignacion.

7. **La operacion esta protegida con `@Transactional`?**  
   Si. `changeStatus`, `assignRoles`, `changeStatus` de asignacion y `deactivateActiveAssignments` son transaccionales.

8. **Se respeta Single Responsibility Principle?**  
   Si. Los controladores no contienen logica de negocio; la regla vive en servicios.

9. **Se respeta Open/Closed Principle?**  
   Si. Se extendieron servicios y repositorios sin reescribir controladores ni entidades principales.

10. **Que endpoints permiten comprobar esta funcionalidad?**  
    - `PATCH /api/person-users/{id}/status`
    - `POST /api/users/{userId}/roles`
    - `GET /api/users/{userId}/roles`
    - `PATCH /api/users/{userId}/roles/{roleId}/status`

## Prueba manual sugerida

1. Crear rol activo.
2. Crear persona con usuario.
3. Asignar rol al usuario.
4. Consultar `GET /api/users/{userId}/roles` y validar que aparece.
5. Desactivar persona con `PATCH /api/person-users/{id}/status` usando `{ "active": false }`.
6. Consultar roles del usuario y validar que ya no aparecen como activos.
7. Intentar asignar un rol al usuario inactivo y validar respuesta `400`.
8. Reactivar persona con `{ "active": true }`.
9. Consultar roles y validar que no se reactivaron automaticamente.
10. Reasignar o reactivar manualmente la asignacion con los endpoints de roles.

## Verificacion realizada

Se ejecuto:

```powershell
mvn -q -DskipTests package
```

El proyecto compilo correctamente.
