# Facultad · Java

Trabajos prácticos de Java de la carrera de **Ingeniería en Sistemas de Información** (UTN, Facultad Regional Mendoza), materia Desarrollo de Software, 2025.

Recorren desde programación orientada a objetos hasta APIs REST con Spring Boot. Cada carpeta es un proyecto independiente con su propio README.

| # | Proyecto | Qué se practica | Tecnologías |
|---|----------|-----------------|-------------|
| 01 | [POO · Traza](01-poo-traza) | Modelado de dominio (empresa, sucursales, artículos, stock) y repositorio en memoria | Java |
| 02 | [Patrones creacionales](02-patrones-creacionales) | Singleton, Factory, Abstract Factory, Builder y Prototype | Java |
| 03 | [Patrones estructurales](03-patrones-estructurales) | Adapter, Bridge, Composite, Decorator, Facade, Flyweight y Proxy | Java |
| 04 | [Hospital con Lombok](04-hospital-lombok) | Sistema de gestión hospitalaria: pacientes, médicos, citas e historias clínicas | Java, Lombok |
| 05 | [Hospital con JPA](05-hospital-jpa) | El mismo dominio, persistido en base de datos | Java, JPA, Hibernate, H2, Gradle |
| 06 | [Consultas JPQL](06-consultas-jpql) | Consultas sobre clientes, facturas y artículos | Java, JPA, Hibernate, JPQL, H2, Gradle |
| 07 | [Programación funcional](07-programacion-funcional) | Streams, lambdas y colecciones | Java, Gradle |
| 08 | [Spring Boot · Tareas](08-spring-boot-tareas) | Primer proyecto Spring Boot: servicios, repositorio y perfiles dev/prod | Java, Spring Boot, Maven |
| 09 | [Spring Boot · Productos API](09-spring-boot-productos-api) | API REST completa con DTOs, validaciones y manejo de errores | Java, Spring Boot, Spring Data JPA, H2, Swagger, Maven |

## Cómo abrir los proyectos

Cada carpeta se abre por separado en IntelliJ IDEA (o tu IDE preferido):

- **01 a 04:** proyectos Java simples. Se corre la clase `Main`.
- **05 a 07:** proyectos Gradle. Se corre la clase principal desde el IDE (en el 05 también funciona `./gradlew run`).
- **08 y 09:** proyectos Spring Boot con Maven. `./mvnw spring-boot:run`.

## Otros proyectos

- [Mutant Detector API](https://github.com/JoaquinYap/mutant-detector-api): API REST con Spring Boot, desplegada en Render, con tests y Docker.
