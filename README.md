# TurnosVigilancia 🛡️

**TurnosVigilancia** es una aplicación web desarrollada en **Java 17** y **Spring Boot 3** diseñada para la administración integral de personal de seguridad privada (vigilantes) y la programación eficiente de turnos de vigilancia en diferentes empresas y puestos.

---

## 📌 Características Principales

* **Gestión de Personal (Vigilantes):**
  * Registro, edición, consulta y eliminación de vigilantes.
  * Manejo de datos clave: Cédula/Documento, nombre, apellido, correo electrónico, teléfono, empresa de seguridad, edad y puesto asignado.
  * Control y conmutación de estado de disponibilidad (Disponible / Ocupado).

* **Programación y Control de Turnos:**
  * Asignación de turnos de vigilancia asociados a un vigilante.
  * Configuración de fechas, horas de inicio/fin, puesto de vigilancia y observaciones.
  * Clasificación por tipo de turno (`DIURNO`, `NOCTURNO`, `REFUERZO`, `24H`).
  * Control del ciclo de vida del turno (`PROGRAMADO`, `EN_CURSO`, `FINALIZADO`, `CANCELADO`).

* **Autenticación y Seguridad Integrada:**
  * Integración con **Auth0** mediante **OAuth2 / OpenID Connect (OIDC)**.
  * Protección de rutas con **Spring Security 6**.
  * Control dinámico de vistas según el estado de autenticación.

* **Doble Interfaz (Web HTML + API REST JSON):**
  * Vistas renderizadas desde el servidor con **Thymeleaf** y estilos **Bootstrap 5**.
  * API RESTful independiente bajo `/api/vigilantes` y `/api/turnos` para consumo por clientes de terceros o clientes móviles.

---

## 🛠️ Tecnologías y Herramientas

* **Lenguaje:** Java 17
* **Framework Backend:** Spring Boot 3.1.4
* **Base de Datos:** MySQL
* **Persistencia / ORM:** Spring Data JPA / Hibernate
* **Seguridad & Identidad:** Spring Security 6, OAuth2 Client, Auth0
* **Frontend / Vistas:** Thymeleaf, HTML5, CSS3, JavaScript, Bootstrap 5
* **Gestor de Construcción:** Apache Maven

---

## 🏛️ Arquitectura del Proyecto

El proyecto sigue una **Arquitectura en Capas (Layered Architecture)** implementando el patrón **MVC**:

```text
com.udea.TurnosVigilancia
├── controllers
│   ├── FrontController.java          # Rutas Web de navegación (Thymeleaf)
│   ├── VigilanteController.java       # Procesamiento de formularios de vigilantes
│   ├── VigilanteRestController.java   # Endpoints API REST para vigilantes (/api/vigilantes)
│   ├── TurnoController.java           # Procesamiento de formularios de turnos
│   └── TurnoRestController.java       # Endpoints API REST para turnos (/api/turnos)
├── entity
│   ├── Vigilante.java                 # Entidad JPA para vigilantes
│   └── Turno.java                     # Entidad JPA para turnos
├── repository
│   ├── VigilanteRepository.java       # Consultas JPA para Vigilantes
│   └── TurnoRepository.java           # Consultas JPA para Turnos
├── services
│   ├── VigilanteService.java          # Lógica de negocio de Vigilantes
│   └── TurnoService.java              # Lógica de negocio de Turnos
├── LogoutConfig.java                  # Manejador de cierre de sesión con Auth0
└── SecurityConfig.java                # Configuración de Spring Security y OAuth2
```

---

## ⚙️ Configuración del Entorno

### 1. Base de Datos (MySQL)
Asegúrate de contar con un servidor MySQL activo y crear la base de datos:
```sql
CREATE DATABASE turnosvigilancia;
```

Configura las credenciales en `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/turnosvigilancia
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.jpa.hibernate.ddl-auto=update
spring.mvc.hiddenmethod.filter.enabled=true
```

### 2. Autenticación OAuth2 (Auth0)
Configura tus credenciales de Auth0 en `src/main/resources/application.yml`:
```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          auth0:
            client-id: TU_CLIENT_ID
            client-secret: TU_CLIENT_SECRET
            scope:
              - openid
              - profile
              - email
        provider:
          auth0:
            issuer-uri: https://TU_DOMINIO_AUTH0.auth0.com/
```

---

## 🚀 Ejecución del Proyecto

Para iniciar la aplicación en tu entorno local usando Maven Wrapper:

```bash
# En Windows:
.\mvnw.cmd spring-boot:run

# En Linux/macOS:
./mvnw spring-boot:run
```

Una vez iniciada, abre tu navegador web e ingresa a:
👉 `http://localhost:8080`

---

## 🌐 Endpoints de la API REST

### Vigilantes (`/api/vigilantes`)
* `GET /api/vigilantes` - Listar todos los vigilantes.
* `GET /api/vigilantes/{id}` - Obtener vigilante por ID.
* `GET /api/vigilantes/disponibles` - Listar solo vigilantes disponibles.
* `POST /api/vigilantes` - Crear un nuevo vigilante.
* `PUT /api/vigilantes/{id}` - Actualizar datos de un vigilante.
* `DELETE /api/vigilantes/{id}` - Eliminar un vigilante.

### Turnos (`/api/turnos`)
* `GET /api/turnos` - Listar todos los turnos.
* `GET /api/turnos/{id}` - Obtener turno por ID.
* `GET /api/turnos/vigilante/{vigilanteId}` - Listar turnos asignados a un vigilante.
* `POST /api/turnos` - Asignar/crear un nuevo turno.
* `PUT /api/turnos/{id}` - Actualizar datos de un turno.
* `PATCH /api/turnos/{id}/estado?estado=FINALIZADO` - Cambiar estado del turno.
* `DELETE /api/turnos/{id}` - Eliminar un turno.

---

## 🔒 Licencia

Todos los derechos reservados. Este proyecto es privado y su código no incluye por el momento una licencia de uso libre o distribución pública.
