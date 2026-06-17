# IDENTITY-004 - DTOs y validaciones

## Objetivo

Crear DTOs de entrada y salida para no exponer entidades directamente y validar los datos enviados por los clientes.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/dto/request/PersonRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/UserRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/CreatePersonUserRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/UpdatePersonUserRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/CreateRoleRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/AssignRolesRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/ChangeStatusRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/response/PersonResponse.java`
- `identity-service/src/main/java/com/parking/identity/dto/response/UserResponse.java`
- `identity-service/src/main/java/com/parking/identity/dto/response/RoleResponse.java`
- `identity-service/src/main/java/com/parking/identity/dto/response/UserRoleResponse.java`
- `identity-service/src/main/java/com/parking/identity/dto/response/PersonUserResponse.java`

## Codigo y logica implementada

DTOs de request:

- `PersonRequest` valida `dni`, `firstName`, `lastName`, `email`, longitudes y formato email.
- `UserRequest` valida password minimo de 8 caracteres. El `username` ya no se recibe desde el cliente, porque se genera automaticamente en el servicio.
- `CreatePersonUserRequest` agrupa datos de persona y usuario en un solo endpoint.
- `UpdatePersonUserRequest` permite actualizar persona y opcionalmente password. El `username` queda estable despues de la creacion.
- `CreateRoleRequest` valida nombre de rol.
- `AssignRolesRequest` usa `Set<UUID>` para evitar duplicados desde el contrato de entrada.
- `ChangeStatusRequest` exige campo `active`.

DTOs de response:

- `PersonResponse` expone datos personales y auditoria.
- `UserResponse` expone usuario, estado, fechas y roles, pero no expone `passwordHash`.
- `RoleResponse` expone informacion del rol.
- `UserRoleResponse` expone asignacion de rol.
- `PersonUserResponse` une persona y usuario en la respuesta del modulo principal.

## Principios SOLID aplicados

- **Single Responsibility Principle:** los DTOs solo definen contratos de entrada y salida.
- **Open/Closed Principle:** las reglas simples de validacion se pueden extender en DTOs sin tocar servicios.

## Criterios de aceptacion

- Las entidades no se exponen en endpoints.
- Se valida entrada con Jakarta Validation.
- `passwordHash` nunca aparece en respuestas.
- El cliente no envia `username`; se genera automaticamente con iniciales, apellido y secuencia.
- La asignacion de roles no acepta listas vacias.

## Resultado esperado

Contratos HTTP claros, seguros y validados.
