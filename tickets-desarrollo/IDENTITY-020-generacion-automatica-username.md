# IDENTITY-020 - Generacion automatica de username

## Objetivo

Implementar la regla de negocio que genera automaticamente el username del usuario durante la creacion de persona + usuario, evitando que el cliente lo envie manualmente.

## Regla implementada

El username se genera con la estructura:

```text
inicialPrimerNombre + inicialSegundoNombre + apellidoPaterno + secuencia
```

Ejemplo:

```text
agcudco12
```

Donde:

- `a`: inicial del primer nombre.
- `g`: inicial del segundo nombre.
- `cudco`: apellido paterno normalizado.
- `12`: secuencia para evitar usernames repetidos.

Para el caso:

```json
{
  "firstName": "Mateo",
  "middleName": "Gabriel",
  "lastName": "Criollo"
}
```

El username generado seria:

```text
mgcriollo01
```

Si ya existe, el siguiente seria:

```text
mgcriollo02
```

## Archivos modificados

- `identity-service/src/main/java/com/parking/identity/dto/request/UserRequest.java`
- `identity-service/src/main/java/com/parking/identity/dto/request/UpdatePersonUserRequest.java`
- `identity-service/src/main/java/com/parking/identity/service/impl/PersonUserServiceImpl.java`
- `postman/identity-service.postman_collection.json`
- `tickets-desarrollo/README.md`
- `tickets-desarrollo/IDENTITY-004-dtos-validaciones.md`
- `tickets-desarrollo/IDENTITY-020-generacion-automatica-username.md`

## Codigo y logica implementada

### `UserRequest`

Se elimino `username` del request de creacion.

Antes:

```java
public record UserRequest(
        @NotBlank @Size(max = 15) String username,
        @NotBlank @Size(min = 8, max = 100) String password
)
```

Ahora:

```java
public record UserRequest(
        @NotBlank @Size(min = 8, max = 100) String password
)
```

### `UpdatePersonUserRequest`

Se elimino `username` del request de actualizacion. El username queda estable despues de la creacion.

### `PersonUserServiceImpl`

Se agrego la generacion automatica:

```java
user.setUsername(generateUsername(request.person()));
```

La funcion `generateUsername`:

1. Obtiene la inicial del primer nombre.
2. Obtiene la inicial del segundo nombre si existe.
3. Normaliza el apellido.
4. Convierte a minusculas.
5. Elimina tildes y caracteres no alfanumericos.
6. Agrega secuencia `01`, `02`, `03`, etc.
7. Valida contra base de datos que no exista el username.
8. Respeta el maximo de 15 caracteres.

## Validaciones realizadas

- `firstName` debe contener al menos un caracter alfanumerico valido.
- `middleName` es opcional; si no existe, no se usa inicial de segundo nombre.
- `lastName` debe contener al menos un caracter alfanumerico valido.
- El username generado no debe existir previamente.
- El username generado no supera 15 caracteres.
- La password sigue siendo obligatoria y minimo de 8 caracteres.
- El cliente no puede forzar manualmente un username.

## Criterios de aceptacion

- Al crear persona + usuario, el request no requiere `username`.
- El username se genera automaticamente.
- Si existe un username igual, se incrementa la secuencia.
- El username queda en la respuesta del usuario.
- El `passwordHash` no se expone.
- La actualizacion no cambia manualmente el username.
- El proyecto compila correctamente.

## Principios SOLID aplicados

- **Single Responsibility Principle:** la generacion del username queda en la capa de servicio, no en el controlador.
- **Open/Closed Principle:** la regla puede extraerse luego a un componente generador sin cambiar los controladores ni DTOs de respuesta.

## Prueba manual sugerida

Request:

```json
{
  "person": {
    "dni": "1723456789",
    "firstName": "Mateo",
    "middleName": "Gabriel",
    "lastName": "Criollo",
    "email": "mateo@email.com",
    "phone": "0999999999",
    "address": "Quito",
    "nationality": "Ecuatoriana"
  },
  "user": {
    "password": "12345678"
  }
}
```

Respuesta esperada:

```json
{
  "user": {
    "username": "mgcriollo01"
  }
}
```

Si se crea otra persona con los mismos nombres y apellido, pero distinto DNI/email, debe generarse:

```text
mgcriollo02
```

## Verificacion realizada

Se ejecuto:

```powershell
mvn -q -DskipTests package
```

El proyecto compilo correctamente.
