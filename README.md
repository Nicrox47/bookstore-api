# bookstore-api

API REST para gestión de librería en línea — Taller Spring Boot

## Requisitos

| Herramienta | Versión mínima |
|---|---|
| Java | 17+ |
| Maven | 3.8+ |
| Git | 2.x |

## Configuración y ejecución local

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-equipo/bookstore-api.git
cd bookstore-api
```

### 2. Variables de entorno

El proyecto usa H2 en memoria por defecto. Solo es obligatoria la variable del secret JWT:

```bash
export JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
```

> En Windows usa `set JWT_SECRET=...` o configúralo en tu IDE.

### 3. Compilar y ejecutar

```bash
mvn clean install
mvn spring-boot:run
```

La API arranca en: `http://localhost:8080/api/v1`

### 4. Consola H2 (base de datos en memoria)

Disponible en: `http://localhost:8080/api/v1/h2-console`

- JDBC URL: `jdbc:h2:mem:bookstoredb`
- Usuario: `sa`
- Contraseña: _(vacía)_

### 5. Swagger UI

Disponible en: `http://localhost:8080/api/v1/swagger-ui.html`

Para probar endpoints protegidos: clic en **Authorize** e ingresa el token con formato `Bearer <token>`.

---

## Endpoints principales

### Auth (público)
| Método | Ruta | Descripción |
|---|---|---|
| POST | `/auth/register` | Registrar nuevo usuario |
| POST | `/auth/login` | Iniciar sesión, retorna JWT |

### Libros (GET público, escritura solo ADMIN)
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/books?page=0&size=10` | Listar libros paginado |
| GET | `/books?authorId=1` | Filtrar por autor |
| GET | `/books?categoryId=2` | Filtrar por categoría |
| GET | `/books/{id}` | Obtener libro por ID |
| POST | `/books` | Crear libro |
| PUT | `/books/{id}` | Actualizar libro |
| DELETE | `/books/{id}` | Eliminar libro |

### Autores (GET público, escritura solo ADMIN)
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/authors` | Listar autores |
| GET | `/authors/{id}` | Obtener autor |
| GET | `/authors/{id}/books` | Libros de un autor |
| POST | `/authors` | Crear autor |
| PUT | `/authors/{id}` | Actualizar autor |
| DELETE | `/authors/{id}` | Eliminar autor |

### Categorías (GET público, escritura solo ADMIN)
| Método | Ruta | Descripción |
|---|---|---|
| GET | `/categories` | Listar categorías |
| GET | `/categories/{id}` | Obtener categoría |
| GET | `/categories/{id}/books` | Libros de una categoría |
| POST | `/categories` | Crear categoría |
| PUT | `/categories/{id}` | Actualizar categoría |
| DELETE | `/categories/{id}` | Eliminar categoría |

### Pedidos (requiere autenticación)
| Método | Ruta | Acceso | Descripción |
|---|---|---|---|
| POST | `/orders` | USER / ADMIN | Crear pedido |
| GET | `/orders` | Solo ADMIN | Ver todos los pedidos |
| GET | `/orders/my` | USER / ADMIN | Ver mis pedidos |
| GET | `/orders/{id}` | Dueño / ADMIN | Ver pedido por ID |
| PATCH | `/orders/{id}/cancel` | Dueño / ADMIN | Cancelar pedido |

---

## Flujo de prueba rápida

```bash
# 1. Registrar usuario
POST /auth/register
{ "name": "Juan", "email": "juan@test.com", "password": "password123" }

# 2. Login
POST /auth/login
{ "email": "juan@test.com", "password": "password123" }
# → copia el token

# 3. Usar token en siguientes requests
Authorization: Bearer <token>

# 4. Crear autor (ADMIN)
POST /authors
{ "name": "Gabriel García Márquez", "biography": "Escritor colombiano..." }

# 5. Crear libro (ADMIN)
POST /books
{ "title": "Cien años de soledad", "price": 29.99, "stock": 50, "isbn": "978-0-06-088328-7", "authorId": 1 }

# 6. Crear pedido (USER autenticado)
POST /orders
{ "items": [{ "bookId": 1, "quantity": 2 }] }
```

---

## Estructura del proyecto

```
com.taller.bookstore
├── config/          # Beans: PasswordEncoder, CORS, OpenAPI, SecurityConfig
├── controller/      # Endpoints HTTP
├── dto/
│   ├── request/     # DTOs de entrada con validaciones
│   └── response/    # DTOs de salida + ApiResponse + ApiErrorResponse
├── entity/          # Entidades JPA
├── exception/
│   ├── custom/      # Excepciones de dominio
│   └── handler/     # GlobalExceptionHandler (@RestControllerAdvice)
├── mapper/          # Mappers manuales (sin MapStruct)
├── repository/      # Spring Data JPA
├── security/        # JwtService, JwtAuthFilter, UserDetailsServiceImpl
└── service/
    └── impl/        # Lógica de negocio
```

## Equipo

| Integrante | Feature |
|---|---|
| | feature/auth-module |
| | feature/book-catalog |
| | feature/order-management |
| | feature/author-category |
