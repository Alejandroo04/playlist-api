# 🎵 Playlist API

API REST desarrollada con Spring Boot para gestionar listas de reproducción y canciones.

## 🚀 Características

- ✅ CRUD completo de listas de reproducción
- ✅ Autenticación HTTP Basic
- ✅ Base de datos H2 en memoria
- ✅ Validación de datos con Jakarta Validation
- ✅ Manejo de errores centralizado
- ✅ 25 pruebas unitarias y de integración
- ✅ Arquitectura en capas (Controller, Service, Repository)

## 📋 Requisitos

- Java 21
- Maven 3.6+

## 🛠️ Tecnologías

- Spring Boot 3.5.9
- Spring Data JPA
- Spring Security
- H2 Database
- Hibernate Validator
- JUnit 5 & Mockito

## ▶️ Ejecutar la Aplicación

```bash
# Clonar el repositorio
git clone https://github.com/Alejandroo04/playlist-api.git
cd playlist-api

# Compilar y ejecutar
./mvnw spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 🔐 Autenticación

La API utiliza HTTP Basic Authentication:

- **Usuario:** `user` / **Password:** `password`
- **Admin:** `admin` / **Password:** `admin`

## 📡 Endpoints

### Crear Lista
```http
POST /lists
Content-Type: application/json
Authorization: Basic user:password

{
  "nombre": "Rock Classics",
  "descripcion": "Las mejores canciones de rock",
  "canciones": [
    {
      "titulo": "Bohemian Rhapsody",
      "artista": "Queen",
      "album": "A Night at the Opera",
      "anno": "1975",
      "genero": "Rock"
    }
  ]
}
```

### Obtener Todas las Listas
```http
GET /lists
Authorization: Basic user:password
```

### Obtener Lista por Nombre
```http
GET /lists/{nombre}
Authorization: Basic user:password
```

### Eliminar Lista
```http
DELETE /lists/{nombre}
Authorization: Basic user:password
```

## 🧪 Ejecutar Tests

```bash
./mvnw test
```

## 📦 Estructura del Proyecto

```
playlist-api/
├── src/
│   ├── main/
│   │   ├── java/com/example/playlist/
│   │   │   ├── config/          # Configuración de seguridad
│   │   │   ├── controller/      # Controladores REST
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── exception/       # Manejo de excepciones
│   │   │   ├── model/           # Entidades JPA
│   │   │   ├── repository/      # Repositorios Spring Data
│   │   │   └── service/         # Lógica de negocio
│   │   └── resources/
│   │       └── application.properties
│   └── test/                    # Pruebas unitarias e integración
├── .gitignore
├── pom.xml
└── README.md
```

## 🗄️ Base de Datos

La aplicación utiliza H2 Database en memoria. Puedes acceder a la consola en:

**URL:** `http://localhost:8080/h2-console`

**Configuración:**
- JDBC URL: `jdbc:h2:mem:playlistdb`
- Username: `sa`
- Password: (vacío)

## 📝 Respuestas HTTP

| Código | Descripción |
|--------|-------------|
| 200 OK | Petición exitosa |
| 201 Created | Lista creada exitosamente |
| 204 No Content | Lista eliminada exitosamente |
| 400 Bad Request | Datos inválidos (ej: nombre vacío) |
| 401 Unauthorized | Credenciales incorrectas |
| 404 Not Found | Lista no encontrada |

## 🧪 Cobertura de Tests

- **25 tests** implementados
- Pruebas de controlador (10)
- Pruebas de servicio (11)
- Pruebas de repositorio (9)
- Pruebas de integración (5)

## 📄 Licencia

Este proyecto fue desarrollado como parte de un ejercicio académico.

## 👤 Autor

**Alejandro García**
- GitHub: [@Alejandroo04](https://github.com/Alejandroo04)

---

⭐ Si te gustó este proyecto, ¡dale una estrella!
