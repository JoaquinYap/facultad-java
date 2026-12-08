# 09 · Spring Boot · Productos API

API REST para administrar productos con **Spring Boot**, **Spring Data JPA** y base **H2**.

## Endpoints (`/api/productos`)

| Método | Ruta | Qué hace |
|--------|------|----------|
| GET | `/api/productos` | Lista todos los productos |
| GET | `/api/productos/{id}` | Busca un producto |
| GET | `/api/productos/categoria/{categoria}` | Filtra por categoría |
| POST | `/api/productos` | Crea un producto |
| PUT | `/api/productos/{id}` | Actualiza un producto |
| PATCH | `/api/productos/{id}/stock` | Actualiza el stock |
| DELETE | `/api/productos/{id}` | Elimina un producto |

## Qué incluye

- **DTOs** separados para entrada y respuesta.
- **Validaciones** con Bean Validation.
- **Manejo global de errores** (`GlobalExceptionHandler`) con excepciones propias para producto inexistente y stock insuficiente.
- Documentación interactiva con **Swagger / OpenAPI** (springdoc).

## Cómo correrlo

```bash
./mvnw spring-boot:run
```

La documentación queda en <http://localhost:8080/docs>.
