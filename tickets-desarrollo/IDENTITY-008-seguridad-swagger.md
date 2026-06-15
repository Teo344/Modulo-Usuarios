# IDENTITY-008 - Seguridad basica y Swagger OpenAPI

## Objetivo

Configurar seguridad inicial sin JWT para permitir pruebas manuales, agregar BCrypt y documentar endpoints con Swagger/OpenAPI.

## Archivos creados

- `identity-service/src/main/java/com/parking/identity/config/SecurityConfig.java`
- `identity-service/src/main/java/com/parking/identity/config/PasswordEncoderConfig.java`
- `identity-service/src/main/java/com/parking/identity/config/OpenApiConfig.java`

## Codigo y logica implementada

`SecurityConfig`:

- Desactiva CSRF para uso REST.
- Permite temporalmente `/api/**`.
- Permite `/v3/api-docs/**`.
- Permite `/swagger-ui/**`.
- Permite `/swagger-ui.html`.
- Deja cualquier otra ruta autenticada para poder agregar JWT despues.

`PasswordEncoderConfig`:

- Declara un bean `PasswordEncoder`.
- Usa `BCryptPasswordEncoder`.
- Permite que los servicios encripten passwords sin acoplarse a una implementacion concreta.

`OpenApiConfig`:

- Define titulo `Parking Identity Service`.
- Define descripcion del modulo.
- Define version `1.0.0`.

Adicionalmente, los controladores incluyen anotaciones Swagger:

- `@Tag`
- `@Operation`

## Principios SOLID aplicados

- **Single Responsibility Principle:** seguridad, password encoder y documentacion viven en configuraciones separadas.
- **Open/Closed Principle:** la configuracion permite agregar JWT despues sin reescribir servicios ni controladores.
- **Dependency Inversion Principle:** servicios dependen de `PasswordEncoder`, no de `BCryptPasswordEncoder` directamente.

## Criterios de aceptacion

- Swagger queda disponible en `/swagger-ui.html`.
- Endpoints `/api/**` se pueden probar sin autenticacion inicialmente.
- Password se encripta con BCrypt.
- La configuracion queda preparada para JWT futuro.

## Resultado esperado

Modulo listo para pruebas manuales y preparado para evolucionar a autenticacion JWT.
