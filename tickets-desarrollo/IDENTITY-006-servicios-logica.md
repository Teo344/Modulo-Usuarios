# IDENTITY-006 - Servicios y logica transaccional

## Objetivo

Implementar la logica de negocio del modulo respetando transacciones, validaciones de duplicados, estados activos e inactivos y reglas de asignacion de roles.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/service/PersonUserService.java`
- `identity-service/src/main/java/com/parking/identity/service/RoleService.java`
- `identity-service/src/main/java/com/parking/identity/service/UserRoleService.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/PersonUserServiceImpl.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/RoleServiceImpl.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/UserRoleServiceImpl.java`

## Codigo y logica implementada

`PersonUserServiceImpl`:

- Crea persona y usuario en una sola transaccion con `@Transactional`.
- Valida duplicados de `dni` y `email`; el `username` se genera automaticamente con secuencia disponible.
- Encripta password con `PasswordEncoder`.
- Guarda persona y usuario usando cascada desde `Person`.
- Lista personas con usuario.
- Consulta persona con usuario por UUID.
- Actualiza persona y usuario.
- Si se envia nueva password en update, la vuelve a encriptar.
- Activa o desactiva persona y usuario juntos.

`RoleServiceImpl`:

- Crea roles.
- Valida duplicado de nombre ignorando mayusculas/minusculas.
- Lista roles.
- Consulta rol por UUID.
- Actualiza rol.
- Activa o desactiva rol.

`UserRoleServiceImpl`:

- Asigna uno o varios roles a un usuario.
- Devuelve `404` si el usuario no existe.
- Devuelve `404` si algun rol no existe.
- Rechaza roles inactivos con `400`.
- Si la asignacion no existe, la crea.
- Si la asignacion existe e inactiva, la reactiva.
- Si ya existe activa, no duplica.
- Lista roles asignados a un usuario.
- Activa o desactiva una asignacion sin eliminarla fisicamente.
- Bloquea la asignacion de roles a usuarios inactivos.
- Al reactivar una asignacion, valida que usuario y rol esten activos.
- Expone una operacion de servicio para desactivar todas las asignaciones activas de un usuario.

## Principios SOLID aplicados

- **Single Responsibility Principle:** cada servicio contiene la logica de un caso funcional.
- **Open/Closed Principle:** los controladores dependen de interfaces y pueden cambiar implementaciones sin alterar HTTP.
- **Dependency Inversion Principle:** las clases de negocio dependen de abstracciones y repositorios.

## Criterios de aceptacion

- Crear persona y usuario es atomico.
- La password se guarda como hash BCrypt.
- No se duplican asignaciones de rol.
- Roles inactivos no se pueden asignar.
- Usuarios inactivos no pueden recibir roles.
- Al desactivar persona/usuario, las asignaciones activas del usuario quedan inactivas.
- Al reactivar persona/usuario, los roles no se reactivan automaticamente.
- Cambios de estado son logicos, no fisicos.

## Resultado esperado

Logica de negocio centralizada, transaccional y preparada para evolucionar.
