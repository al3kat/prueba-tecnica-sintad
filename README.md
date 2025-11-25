# Sintad Technical Test – REST API

Este proyecto es una **API REST construida con Spring Boot** como parte de la **prueba técnica de Sintad**. Incluye autenticación por medio de JWT con roles (`ADMIN`, `USER`), documentación con Swagger, base de datos en Docker y scripts SQL para inicialización.

---

## 🚀 Tecnologías utilizadas

* **Java 17**
* **Spring Boot** (Web, Data JPA, Validation, Security)
* **PostgreSQL**
* **Docker + ~~Docker Compose~~**
* **JPA/Hibernate**
* **Springdoc OpenAPI (Swagger UI)**

---

## 📁 Estructura general del proyecto

* `src/main/java/.../security` → Configuracion de seguridad
* `src/main/java/.../exception` → Configuracion de excepciones
* `src/main/java/.../controller` → Controladores REST
* `src/main/java/.../service` → Lógica de negocio
* `src/main/java/.../repository` → Repositorios JPA
* `src/main/java/.../dto` → Objetos de transferencia de datos
* `src/main/java/.../entity` → Entidades del modelo
* `src/main/resources/application.properties` → Configuración del proyecto
* `database.sql` → Script SQL con creación de tablas e inserts
* `ColeccionSINTADtest.postman_collection.json` → Colección de Postman para pruebas

---

## 🐳 Levantar la base de datos con Docker

Este proyecto NO usa docker-compose.
En su lugar, levantas la base de datos con un único comando Docker utilizando la imagen oficial de PostgreSQL:


```bash
docker run --name postgres-test \
  -e POSTGRES_DB=bd_test \
  -e POSTGRES_USER=ale \
  -e POSTGRES_PASSWORD=123456 \
  -p 5432:5432 \
  -d postgres:16
```

### Cargar el archivo SQL inicial (database.sql)

Una vez que el contenedor está corriendo:

```bash
docker cp src/main/resources/database.sql postgres-test:/database.sql
```
```bash
docker exec -it postgres-test bash
psql -U ale -d bd_test -f /database.sql
```

Esto creará la base de datos **bd_test** y ejecutará automáticamente el script `database.sql`.

---

## ⚙️ Configuración de Spring Boot

El `application.properties` utiliza variables de entorno:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bd_test
spring.datasource.username=${bd.username}
spring.datasource.password=${bd.password}

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
```

Ejemplo al ejecutar la app:

```bash
java -Dbd.username=ale -Dbd.password=123456 -jar app.jar
```

---

## 🔐 Seguridad y Roles

La aplicación usa seguridad JWT basada en roles:

### Roles disponibles:

* `ADMIN`
* `USER`

Dependiendo de la ruta, ciertos endpoints pueden requerir permisos especiales.

---

## 📘 Documentación Swagger

Swagger UI está disponible automáticamente en:

```
http://localhost:8080/swagger-ui/index.html
```

Es la forma principal de explorar y probar todos los endpoints de la API.

La especificación OpenAPI en JSON está en:

```
http://localhost:8080/v3/api-docs
```

---

## 🧪 Pruebas con Postman

El repositorio incluye una colección Postman lista para usar:

* Importa `ColeccionSINTADtest.postman_collection.json` en Postman.
* Actualiza las variables según sea necesario:

    * `baseURL`: `http://localhost:8080`
    * Credenciales de usuario (ADMIN/USER)

---

## 🗄️ Base de Datos: `database.sql`

El archivo contiene:

* Creación de tablas
* Relaciones
* Inserts iniciales (categorías, proveedores, productos y usuarios)

Esto permite levantar la app sin datos manuales.

---

## ▶️ Cómo ejecutar la aplicación

### 1. Levantar PostgreSQL con Docker:

### 2. Ejecutar la aplicación Spring Boot

Desde un IDE o con:

```bash
mvn spring-boot:run
```
### 3. La aplicacion automaticamente creará el usuario admin con el rol `ADMIN`


---

## 📦 Endpoints


### Categorías

```
GET /categorias
GET /categorias/{id}
POST /categorias
PUT /categorias/{id}
DELETE /categorias/{id}
```

### Proveedores

```
GET /proveedores
GET /proveedores/{id}
POST /proveedores
PUT /proveedores/{id}
DELETE /proveedores/{id}
```

### Productos

```
GET /productos
GET /productos/{id}
GET /productos/filtro
POST /productos
PUT /productos/{id}
delete /productos/{id}
```

### Autenticación

```
POST /auth/signin
POST /auth/signup
```

---

## 📄 Licencia

Proyecto creado para la **Prueba Técnica Sintad**.
