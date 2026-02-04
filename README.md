# TestFullStack Backend

API REST desarrollada con Spring Boot para la gestión de personas.

## Tecnologías

- Java
- Spring Boot
- Spring Data JPA
- Maven
- postgresql

## Requisitos

- Java 17 o superior
- Maven 3.6+
- postgresql

## Configuración

1. Configurar la base de datos en `src/main/resources/application.yml`
2. Crear la base de datos en postgresql

## Ejecutar el proyecto

```bash
./mvnw spring-boot:run
```

O en Windows:

```bash
mvnw.cmd spring-boot:run
```

## API Endpoints

### Personas

- `GET /api/v1/personas` - Listar todas las personas
- `POST /api/v1/personas` - Crear una nueva persona
## Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/example/persona/
│   │   ├── controller/      # Controladores REST
│   │   ├── service/         # Lógica de negocio
│   │   ├── repository/      # Acceso a datos
│   │   ├── entity/          # Entidades JPA
│   │   ├── dto/             # Objetos de transferencia
│   │   └── configuration/   # Configuración
│   └── resources/
│       └── application.yml  # Configuración de la aplicación
```
