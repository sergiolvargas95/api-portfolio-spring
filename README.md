# Portfolio API

API REST para gestión de portafolios personales con autenticación JWT y panel administrativo.

## Características

- **Autenticación JWT**: Sistema de autenticación seguro con tokens JWT
- **APIs Públicas**: Endpoints para mostrar información del portafolio
- **APIs Administrativas**: Panel de administración con CRUD completo
- **Base de Datos MySQL**: Persistencia de datos con JPA/Hibernate
- **Validación**: Validación de datos de entrada con Bean Validation
- **Manejo de Errores**: Sistema global de manejo de excepciones
- **CORS**: Configurado para desarrollo frontend

## Tecnologías

- **Spring Boot 3.3.0**
- **Spring Security** con JWT
- **Spring Data JPA**
- **MySQL**
- **Maven**
- **Java 21**

## Configuración

### Prerrequisitos

- Java 21
- MySQL 8.0+
- Maven 3.6+

### Base de Datos

1. Crear una base de datos MySQL llamada `portfolio_db`
2. Configurar las credenciales en `application.properties`

### Configuración de Propiedades

Editar `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/portfolio_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

# JWT Configuration
jwt.secret=tu_clave_secreta_jwt
jwt.expiration=86400000
jwt.refresh-token.expiration=604800000
```

### Ejecución

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## Endpoints de Autenticación

### Registro de Usuario
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "admin",
  "email": "admin@example.com",
  "password": "password123"
}
```

### Login
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "password123"
}
```

### Refresh Token
```http
POST /api/auth/refresh-token
Authorization: Bearer <refresh_token>
```

### Test de Autenticación
```http
GET /api/auth/test
Authorization: Bearer <access_token>
```

## APIs Públicas

### Información Personal
```http
GET /api/public/portfolio/personal-info
```

### Información de Contacto
```http
GET /api/public/portfolio/contact-info
```

### Proyectos
```http
GET /api/public/portfolio/projects
```

### Tecnologías
```http
GET /api/public/portfolio/technologies
```

### Educación
```http
GET /api/public/portfolio/education
```

### Redes Sociales
```http
GET /api/public/portfolio/social-networks
```

## APIs Administrativas

**Nota**: Todas las APIs administrativas requieren autenticación JWT.

### Información Personal
```http
GET /api/admin/personal-info/{userId}
POST /api/admin/personal-info/{userId}
PUT /api/admin/personal-info/{userId}
```

### Información de Contacto
```http
GET /api/admin/contact-info/{userId}
POST /api/admin/contact-info/{userId}
PUT /api/admin/contact-info/{userId}
```

### Proyectos
```http
GET /api/admin/projects/{userId}
GET /api/admin/projects/{userId}/{projectId}
POST /api/admin/projects/{userId}
PUT /api/admin/projects/{userId}/{projectId}
DELETE /api/admin/projects/{userId}/{projectId}
```

### Tecnologías
```http
GET /api/admin/technologies/{userId}
GET /api/admin/technologies/{userId}/{technologyId}
POST /api/admin/technologies/{userId}
PUT /api/admin/technologies/{userId}/{technologyId}
DELETE /api/admin/technologies/{userId}/{technologyId}
GET /api/admin/technologies/{userId}/search?name={name}
```

### Educación
```http
GET /api/admin/education/{userId}
GET /api/admin/education/{userId}/{educationId}
POST /api/admin/education/{userId}
PUT /api/admin/education/{userId}/{educationId}
DELETE /api/admin/education/{userId}/{educationId}
```

### Redes Sociales
```http
GET /api/admin/social-networks/{userId}
GET /api/admin/social-networks/{userId}/{socialNetworkId}
POST /api/admin/social-networks/{userId}
PUT /api/admin/social-networks/{userId}/{socialNetworkId}
DELETE /api/admin/social-networks/{userId}/{socialNetworkId}
GET /api/admin/social-networks/{userId}/search?name={name}
```

## Estructura del Proyecto

```
src/main/java/com/portfolio/api/
├── auth/
│   ├── controllers/
│   ├── DTOs/
│   ├── models/
│   ├── repositories/
│   ├── security/
│   └── services/
├── admin/
│   ├── controllers/
│   ├── DTOs/
│   ├── models/
│   ├── repositories/
│   └── services/
├── publicapi/
│   ├── controllers/
│   ├── DTOs/
│   └── services/
└── shared/
    ├── exceptions/
    └── responses/
```

## Usuario por Defecto

La aplicación incluye un usuario administrador por defecto:

- **Username**: `admin`
- **Password**: `admin123`
- **Email**: `admin@portfolio.com`

## Seguridad

- **JWT Tokens**: Autenticación stateless con tokens JWT
- **BCrypt**: Encriptación de contraseñas
- **CORS**: Configurado para desarrollo
- **Validación**: Validación de datos de entrada
- **Autorización**: Control de acceso basado en roles

## Respuestas de API

Todas las respuestas siguen el formato:

```json
{
  "success": true,
  "message": "Operación exitosa",
  "data": {
    // Datos de la respuesta
  }
}
```

## Manejo de Errores

Los errores se manejan de forma consistente:

```json
{
  "success": false,
  "message": "Descripción del error",
  "data": null
}
```

## Desarrollo

### Compilar
```bash
mvn clean compile
```

### Ejecutar Tests
```bash
mvn test
```

### Generar JAR
```bash
mvn clean package
```

## Licencia

Este proyecto está bajo la Licencia MIT.
