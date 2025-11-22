# Videoteca Backend (Spring Boot)

Autor: Fabian Sneider Martinez Moreno
Universidad: Ucundinamarca
Cadi: Programacion ll
Gestor del conocimiento: Pedro Melendez
Año: 2025


## Estructura
- Entidades: Pelicula, Genero, Actor (relación muchos a muchos entre Pelicula y Actor)
- Endpoints:
  - GET /peliculas
  - GET /peliculas/{id}
  - POST /peliculas
  - PUT /peliculas/{id}
  - DELETE /peliculas/{id}
  - POST /peliculas/{id}/actores  (body: [1,2,3])
  - Endpoints análogos en /generos y /actores

## Configuración
1. Crear la base de datos con `sql/create_tables.sql`.
2. Actualizar `src/main/resources/application.properties` con tu usuario y contraseña de MySQL.
3. Compilar:
   ```
   mvn clean package
   ```
4. Ejecutar:
   ```
   mvn spring-boot:run
   ```

## Pruebas
Se incluye una colección básica de Postman en `postman/videoteca.postman_collection.json`.

