# Tickets de desarrollo - Modulo de identidad

Esta carpeta documenta los tickets implementados para el modulo de gestion de personas, usuarios, roles y asignacion de roles del servicio `identity-service`.

## Orden de implementacion

1. [IDENTITY-001 - Diagnostico y compatibilidad del proyecto](IDENTITY-001-diagnostico-compatibilidad.md)
2. [IDENTITY-002 - Configuracion base y migracion Flyway](IDENTITY-002-configuracion-migracion.md)
3. [IDENTITY-003 - Entidades JPA y modelo de persistencia](IDENTITY-003-entidades-jpa.md)
4. [IDENTITY-004 - DTOs y validaciones](IDENTITY-004-dtos-validaciones.md)
5. [IDENTITY-005 - Repositorios y mappers](IDENTITY-005-repositorios-mappers.md)
6. [IDENTITY-006 - Servicios y logica transaccional](IDENTITY-006-servicios-logica.md)
7. [IDENTITY-007 - Controladores REST y manejo de errores](IDENTITY-007-controladores-errores.md)
8. [IDENTITY-008 - Seguridad basica y Swagger OpenAPI](IDENTITY-008-seguridad-swagger.md)
9. [IDENTITY-019 - Desactivacion logica de usuario y roles asociados](IDENTITY-019-desactivacion-logica-usuario-roles.md)
10. [IDENTITY-020 - Generacion automatica de username](IDENTITY-020-generacion-automatica-username.md)

## Verificacion realizada

Se verifico la compilacion del proyecto con:

```powershell
mvn -q -DskipTests package
mvn -q -DskipTests test-compile
```

Ambos comandos finalizaron correctamente.
