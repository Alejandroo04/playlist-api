# Playlist API - Backend de Lista de Reproducción

API REST desarrollada con Spring Boot para gestionar listas de reproducción y canciones.

## 🚀 Estado de la Aplicación

✅ **Aplicación ejecutándose en:** `http://localhost:8080`

## 📋 Características Implementadas

- ✅ API RESTful con Spring Boot 3.5.9
- ✅ Base de datos H2 en memoria
- ✅ Autenticación HTTP Basic
- ✅ Validación de datos con Jakarta Validation
- ✅ Manejo de excepciones centralizado
- ✅ Arquitectura en capas (Controller, Service, Repository)
- ✅ DTOs para separar modelo de dominio de API

## 🔐 Credenciales de Acceso

### Usuario Normal
- **Username:** `user`
- **Password:** `password`

### Administrador
- **Username:** `admin`
- **Password:** `admin`

## 📡 Endpoints Disponibles

### 1. Crear una lista de reproducción
```http
POST http://localhost:8080/lists
Content-Type: application/json
Authorization: Basic user password

{
  "nombre": "Lista 1",
  "descripcion": "Lista de canciones de Spotify",
  "canciones": [
    {
      "titulo": "Bohemian Rhapsody",
      "artista": "Queen",
      "album": "A Night at the Opera",
      "anno": "1975",
      "genero": "Rock"
    },
    {
      "titulo": "Imagine",
      "artista": "John Lennon",
      "album": "Imagine",
      "anno": "1971",
      "genero": "Rock"
    }
  ]
}
```

**Respuesta exitosa (201 Created):**
```json
{
  "id": 1,
  "nombre": "Lista 1",
  "descripcion": "Lista de canciones de Spotify",
  "canciones": [
    {
      "titulo": "Bohemian Rhapsody",
      "artista": "Queen",
      "album": "A Night at the Opera",
      "anno": "1975",
      "genero": "Rock"
    },
    {
      "titulo": "Imagine",
      "artista": "John Lennon",
      "album": "Imagine",
      "anno": "1971",
      "genero": "Rock"
    }
  ]
}
```

### 2. Obtener todas las listas
```http
GET http://localhost:8080/lists
Authorization: Basic user password
```

### 3. Obtener una lista específica
```http
GET http://localhost:8080/lists/Lista 1
Authorization: Basic user password
```

**Respuesta (404 Not Found) si no existe:**
```json
{
  "error": "Si la lista no existe, debe devolver un '404 Not Found'"
}
```

### 4. Eliminar una lista
```http
DELETE http://localhost:8080/lists/Lista 1
Authorization: Basic user password
```

**Respuesta exitosa:** `204 No Content`

## 🧪 Probar la API

### Opción 1: Usando PowerShell (cURL)
```powershell
# Crear una lista
$headers = @{
    "Content-Type" = "application/json"
}
$body = @{
    nombre = "Mi Playlist"
    descripcion = "Lista de mis canciones favoritas"
    canciones = @(
        @{
            titulo = "Hey Jude"
            artista = "The Beatles"
            album = "Hey Jude"
            anno = "1968"
            genero = "Rock"
        }
    )
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/lists" -Method Post -Headers $headers -Body $body -Credential (Get-Credential)
```

### Opción 2: Usando Postman o Advanced REST Client
1. Abre Postman o Advanced REST Client
2. Configura la autenticación: **Type:** Basic Auth
   - Username: `user`
   - Password: `password`
3. Realiza las peticiones según los ejemplos anteriores

### Opción 3: Usando curl (si lo tienes instalado)
```bash
# Crear una lista
curl -X POST http://localhost:8080/lists \
  -u user:password \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Rock Classics",
    "descripcion": "Las mejores canciones de rock",
    "canciones": [
      {
        "titulo": "Stairway to Heaven",
        "artista": "Led Zeppelin",
        "album": "Led Zeppelin IV",
        "anno": "1971",
        "genero": "Rock"
      }
    ]
  }'

# Obtener todas las listas
curl -X GET http://localhost:8080/lists -u user:password

# Obtener una lista específica
curl -X GET "http://localhost:8080/lists/Rock Classics" -u user:password

# Eliminar una lista
curl -X DELETE "http://localhost:8080/lists/Rock Classics" -u user:password
```

## 🗄️ Base de Datos H2 Console

Puedes acceder a la consola de H2 para ver los datos:

**URL:** `http://localhost:8080/h2-console`

**Configuración de conexión:**
- JDBC URL: `jdbc:h2:mem:playlistdb`
- Username: `sa`
- Password: (dejar en blanco)

## 📁 Estructura del Proyecto

```
playlist-api/
├── src/main/java/com/example/playlist/
│   ├── config/
│   │   └── SecurityConfig.java          # Configuración de seguridad
│   ├── controller/
│   │   └── ListaController.java         # Endpoints REST
│   ├── dto/
│   │   ├── CancionDTO.java              # DTO de Canción
│   │   ├── ListaDTO.java                # DTO de Lista
│   │   └── CreateListaRequest.java      # DTO para crear listas
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java  # Manejo de errores
│   │   └── ResourceNotFoundException.java
│   ├── model/
│   │   ├── Cancion.java                 # Entidad Canción
│   │   └── Lista.java                   # Entidad Lista
│   ├── repository/
│   │   ├── CancionRepository.java       # Repositorio de Canción
│   │   └── ListaRepository.java         # Repositorio de Lista
│   ├── service/
│   │   └── ListaService.java            # Lógica de negocio
│   └── PlaylistApiApplication.java      # Clase principal
└── src/main/resources/
    └── application.properties           # Configuración de la app
```

## 🛠️ Tecnologías Utilizadas

- **Java 21**
- **Spring Boot 3.5.9**
- **Spring Data JPA**
- **Spring Security**
- **H2 Database** (en memoria)
- **Hibernate Validator**
- **Maven**

## ▶️ Cómo Ejecutar

### Requisito: JDK 21 instalado

```powershell
# Navegar al directorio del proyecto
cd "C:\Users\Alejandro Garcia\Documents\playlist-api"

# Configurar JAVA_HOME (necesario para Maven)
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Ejecutar la aplicación
.\mvnw.cmd spring-boot:run
```

### Desde IntelliJ IDEA
1. Abre el proyecto en IntelliJ IDEA
2. Espera a que Maven descargue las dependencias
3. Haz clic derecho en `PlaylistApiApplication.java`
4. Selecciona "Run 'PlaylistApiApplication'"

## 🧪 Validaciones Implementadas

- ✅ El nombre de la lista es **obligatorio** (error 400 si es null o vacío)
- ✅ Si una lista no existe, retorna **404 Not Found**
- ✅ Eliminación exitosa retorna **204 No Content**
- ✅ Creación exitosa retorna **201 Created** con la ubicación de la lista

## 📝 Ejemplos de Respuestas de Error

### 400 Bad Request (nombre vacío)
```json
{
  "error": "El nombre de la lista no es válido (ej: null) debe devolver un error '400 Bad Request'"
}
```

### 404 Not Found (lista no existe)
```json
{
  "error": "Si la lista no existe, debe devolver un '404 Not Found'"
}
```

## 🔄 Para Detener la Aplicación

Presiona `Ctrl + C` en la terminal donde está corriendo la aplicación.

## 📧 Soporte

Para cualquier duda o problema, revisa los logs de la aplicación en la terminal.

---

**¡La aplicación está lista para usar! 🎵**

