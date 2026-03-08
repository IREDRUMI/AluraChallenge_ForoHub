Markdown
# ForoHub API - Alura Challenge

Proyecto desarrollado para el desafio ForoHub, una API REST para la gestion de topicos de un foro, construida con Spring Boot 3 y persistencia en MySQL.

## Tecnologias Utilizadas
* Java 17
* Maven
* Spring Boot 3.4.3
* MySQL
* Flyway (Migraciones de base de datos)
* Spring Security & JWT (Autenticacion y Autorizacion)
* Springdoc OpenAPI (Swagger) (Documentacion interactiva)

---

## Configuracion de Seguridad (Variables de Env)
Este proyecto utiliza variables de entorno para proteger datos sensibles. Configura estas variables en tu IDE antes de ejecutar:

* **DATABASE_URL**: `jdbc:mysql://localhost:3306/forohub`
* **DATABASE_USERNAME**: Tu usuario de MySQL
* **DATABASE_PASSWORD**: Tu contrasena de MySQL
* **JWT_SECRET**: Clave secreta para la firma de tokens

---

## Pasos para la Instalacion

1. **Base de Datos**: 
   Crea la base de datos manualmente:
   ```sql
   CREATE DATABASE forohub;

2. **Ejecucion**:
    Ejecuta el proyecto desde la terminal:
    Bash
    mvn spring-boot:run

## Endpoints Principales

| Metodo | Endpoint | Descripcion |
| :--- | :--- | :--- |
| POST | /login | Autenticacion. Retorna el Token JWT. |
| GET | /topicos | Lista todos los topicos (Paginado). |
| POST | /topicos | Crea un nuevo topico (Requiere Token). |
| PUT | /topicos/{id} | Actualiza titulo y mensaje de un topico. |
| DELETE | /topicos/{id} | Realiza el borrado logico del topico. |

Documentacion Interactiva (Swagger)
Puedes probar los endpoints en tiempo real accediendo a:
http://localhost:8080/swagger-ui.html

Usuario de Prueba (Seed)Login: admin@forohub.com
Password: 123456(Nota: La contraseña debe estar encriptada con BCrypt en la base de datos).