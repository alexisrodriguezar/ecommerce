# Hardware RDZ - API REST E-Commerce (Proyecto Final Talento Tech)

API RESTful desarrollada en **Java 21** con **Spring Boot**, **Spring Data JPA** y **MySQL**, integrada con el frontend de la tienda de hardware **Hardware RDZ**.

## Tecnologías utilizadas

* Java 21
* Spring Boot 3 (Spring Web, Spring Data JPA, Spring Validation)
* MySQL
* Maven
* HTML5, CSS3 y JavaScript (servidos como archivos estáticos desde Spring Boot)

## Arquitectura del proyecto

El backend sigue una organización por capas dentro de `com.techlab.ecommerce`:

* `controller`: endpoints REST y códigos de respuesta HTTP (`200`, `201`, `400`, `404`).
* `service`: lógica de negocio y validación de productos duplicados.
* `repository`: acceso a datos con Spring Data JPA.
* `model`: entidad `Producto` persistida en MySQL con validaciones Jakarta.
* `exception`: excepciones personalizadas y manejo centralizado con `@RestControllerAdvice`.
* `config`: carga inicial automática del catálogo de productos (`DataInitializer`).

## Cómo ejecutar el proyecto

1. Clonar el repositorio:

```bash
git clone https://github.com/alexisrodriguezar/ecommerce.git
```

2. Asegurarse de tener el servidor de **MySQL** ejecutándose localmente.
3. Duplicar el archivo `src/main/resources/application.properties.example`, renombrarlo a `application.properties` y completar tus credenciales:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
```

*(La base de datos `hardware_rdz_db`, la tabla `productos` y los 6 productos iniciales se crean automáticamente al iniciar la aplicación).*

4. Ejecutar `EcommerceApplication` desde IntelliJ IDEA o por consola con Maven:

```bash
mvn spring-boot:run
```

5. Abrir la tienda web en el navegador: `http://localhost:8080`

## Endpoints disponibles

Base URL: `http://localhost:8080/api/productos`

| Método | Endpoint | Descripción | Códigos HTTP |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/productos` | Lista todos los productos (acepta `?nombre=` para buscar) | `200` |
| `GET` | `/api/productos/{id}` | Obtiene el detalle de un producto por ID | `200`, `404` |
| `POST` | `/api/productos` | Crea un nuevo producto validando los campos | `201`, `400` |
| `PUT` | `/api/productos/{id}` | Actualiza un producto existente | `200`, `400`, `404` |
| `DELETE` | `/api/productos/{id}` | Elimina un producto por ID | `200`, `404` |

### Ejemplo de cuerpo JSON para `POST` y `PUT`

```json
{
  "nombre": "Kingston Fury 16GB DDR4",
  "descripcion": "Memoria RAM 3200MHz CL16",
  "precio": 65000.0,
  "categoria": "Memorias",
  "imagenUrl": "img/placa-de-video.jpg",
  "stock": 20
}
```