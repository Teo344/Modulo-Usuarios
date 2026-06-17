# Pruebas Postman - identity-service

## 1. Verificar que la base de datos esta levantada

Desde la raiz del proyecto:

```powershell
docker ps
```

Debe aparecer el contenedor:

```text
parking-identity-db
```

## 2. Verificar que las tablas existen

```powershell
docker exec parking-identity-db psql -U postgres -d parking_identity -c "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' ORDER BY table_name;"
```

Resultado esperado:

```text
persons
roles
user_role
users
```

## 3. Levantar el servicio Spring Boot

Desde `identity-service`:

```powershell
mvn spring-boot:run
```

El servicio queda disponible en:

```text
http://localhost:8081
```

Swagger:

```text
http://localhost:8081/swagger-ui.html
```

## 4. Importar en Postman

Importa estos dos archivos:

- `postman/identity-service.postman_collection.json`
- `postman/identity-service.postman_environment.json`

Luego selecciona el environment `Identity Service Local`.

## 5. Orden recomendado de ejecucion

1. Health - Swagger OpenAPI
2. Crear rol ADMIN
3. Crear rol OPERADOR
4. Crear persona con usuario
5. Asignar ADMIN y OPERADOR al usuario
6. Consultar roles activos del usuario
7. Consultar persona con usuario
8. Desactivar rol OPERADOR
9. Intentar asignar rol OPERADOR inactivo
10. Desactivar persona y usuario
11. Consultar roles del usuario despues de desactivar
12. Intentar asignar ADMIN a usuario inactivo
13. Reactivar persona y usuario
14. Consultar roles despues de reactivar usuario
15. Reactivar asignacion ADMIN manualmente
16. Validar duplicado de DNI/email/username

## 6. Consultas utiles a base de datos

Ver datos de persona y usuario:

```powershell
docker exec parking-identity-db psql -U postgres -d parking_identity -c "SELECT p.id, p.dni, p.active AS person_active, u.username, u.active AS user_active FROM persons p JOIN users u ON u.id_person = p.id;"
```

Ver roles:

```powershell
docker exec parking-identity-db psql -U postgres -d parking_identity -c "SELECT id, name, active FROM roles ORDER BY name;"
```

Ver asignaciones:

```powershell
docker exec parking-identity-db psql -U postgres -d parking_identity -c "SELECT id_user, id_role, active, assigned_at, updated_at FROM user_role;"
```

## 7. Notas importantes

- La coleccion guarda automaticamente `adminRoleId`, `operatorRoleId` y `userId` desde las respuestas.
- Si ejecutas la coleccion varias veces sobre la misma base, algunas creaciones devolveran `409 Conflict` por duplicados. Eso es correcto para los casos de validacion, pero para repetir el flujo desde cero necesitas una base limpia.
- Al desactivar una persona, tambien se desactiva su usuario y sus asignaciones activas en `user_role`.
- Al reactivar la persona/usuario, los roles no se reactivan automaticamente.
