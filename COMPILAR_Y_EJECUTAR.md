# 🚀 Guía Completa: Compilar y Ejecutar Playlist API

## 📋 Requisitos Previos

- ✅ **JDK 21** instalado (ya lo tienes en `C:\Program Files\Java\jdk-21`)
- ✅ **Maven** (incluido con el proyecto mediante Maven Wrapper)
- ✅ **IntelliJ IDEA** (opcional, ya lo tienes)

---

## 🛠️ Compilar el Proyecto

### Opción 1: Usando Maven Wrapper (Recomendado)

```powershell
# Navegar al directorio del proyecto
cd "C:\Users\Alejandro Garcia\Documents\playlist-api"

# Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Compilar el proyecto (sin ejecutar tests)
.\mvnw.cmd clean package -DskipTests
```

### Opción 2: Compilar con Tests

```powershell
# Compilar Y ejecutar todas las pruebas unitarias
.\mvnw.cmd clean package
```

### Opción 3: Solo compilar (sin empaquetar)

```powershell
# Solo compilar las clases
.\mvnw.cmd compile
```

---

## ▶️ Ejecutar la Aplicación

### Opción 1: Ejecutar con Maven (Recomendado para desarrollo)

```powershell
# Configurar JAVA_HOME
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Ejecutar la aplicación
.\mvnw.cmd spring-boot:run
```

**La aplicación estará disponible en:** `http://localhost:8080`

### Opción 2: Ejecutar el JAR compilado

```powershell
# Primero compilar el proyecto
.\mvnw.cmd clean package -DskipTests

# Luego ejecutar el JAR generado
java -jar target/playlist-api-0.0.1-SNAPSHOT.jar
```

### Opción 3: Desde IntelliJ IDEA

1. Abre el proyecto en IntelliJ IDEA
2. Busca la clase `PlaylistApiApplication.java`
3. Haz clic derecho → **Run 'PlaylistApiApplication'**
4. O presiona **Shift + F10**

---

## 🧪 Ejecutar Tests

### Ejecutar TODOS los tests

```powershell
.\mvnw.cmd test
```

### Ejecutar un test específico

```powershell
# Ejecutar solo los tests del controlador
.\mvnw.cmd test -Dtest=ListaControllerTest

# Ejecutar solo los tests del servicio
.\mvnw.cmd test -Dtest=ListaServiceTest

# Ejecutar solo los tests de integración
.\mvnw.cmd test -Dtest=PlaylistApiIntegrationTest
```

### Ver reporte de tests

```powershell
# Los reportes se generan en:
.\target\surefire-reports\
```

---

## 🔧 Comandos Útiles de Maven

### Limpiar el proyecto

```powershell
# Eliminar el directorio target
.\mvnw.cmd clean
```

### Instalar dependencias

```powershell
# Descargar todas las dependencias
.\mvnw.cmd dependency:resolve
```

### Verificar el proyecto

```powershell
# Compilar y ejecutar tests
.\mvnw.cmd verify
```

### Ver el árbol de dependencias

```powershell
.\mvnw.cmd dependency:tree
```

---

## 📦 Empaquetar la Aplicación

### Crear JAR ejecutable

```powershell
# Genera el archivo JAR en target/
.\mvnw.cmd clean package -DskipTests
```

El JAR se generará en: `target/playlist-api-0.0.1-SNAPSHOT.jar`

### Crear JAR sin dependencias embebidas

```powershell
.\mvnw.cmd clean package -DskipTests -Dmaven.test.skip=true
```

---

## 🐛 Depuración (Debug)

### Ejecutar en modo debug

```powershell
# Iniciar con debug habilitado en puerto 5005
.\mvnw.cmd spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=n,address=5005"
```

### Debug desde IntelliJ IDEA

1. Haz clic en el ícono de **Debug** (🐞)
2. O presiona **Shift + F9**
3. Coloca breakpoints haciendo clic en el margen izquierdo del código

---

## 📊 Verificar el Estado de la Aplicación

### Una vez que la aplicación esté corriendo:

```powershell
# Verificar que está corriendo
# Deberías ver el mensaje:
# "Started PlaylistApiApplication in X seconds"
```

### Endpoints disponibles:

- **API Base:** `http://localhost:8080`
- **H2 Console:** `http://localhost:8080/h2-console`
- **Crear lista:** `POST http://localhost:8080/lists`
- **Ver listas:** `GET http://localhost:8080/lists`
- **Ver lista:** `GET http://localhost:8080/lists/{nombre}`
- **Eliminar lista:** `DELETE http://localhost:8080/lists/{nombre}`

---

## 🔐 Credenciales de Autenticación

Recuerda que la API requiere autenticación HTTP Basic:

- **Usuario:** `user` / **Password:** `password`
- **Admin:** `admin` / **Password:** `admin`

---

## 🛑 Detener la Aplicación

### Si está corriendo en terminal:

```powershell
# Presiona Ctrl + C
```

### Si está corriendo en IntelliJ:

- Haz clic en el botón **Stop** (⏹️) rojo
- O presiona **Ctrl + F2**

---

## 📝 Flujo de Trabajo Típico

### 1. Desarrollo inicial:

```powershell
# Compilar por primera vez
.\mvnw.cmd clean install
```

### 2. Durante el desarrollo:

```powershell
# Ejecutar la aplicación
.\mvnw.cmd spring-boot:run

# En otra terminal, ejecutar tests cuando hagas cambios
.\mvnw.cmd test
```

### 3. Antes de commit/push:

```powershell
# Compilar y ejecutar todos los tests
.\mvnw.cmd clean verify
```

### 4. Para producción:

```powershell
# Generar JAR final
.\mvnw.cmd clean package -DskipTests
```

---

## 🔍 Solución de Problemas

### Error: "No compiler is provided"

**Solución:**
```powershell
# Configurar JAVA_HOME antes de ejecutar Maven
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```

### Error: Puerto 8080 ya está en uso

**Solución 1:** Cambiar el puerto en `application.properties`:
```properties
server.port=8081
```

**Solución 2:** Matar el proceso en el puerto 8080:
```powershell
# Ver qué proceso usa el puerto 8080
netstat -ano | findstr :8080

# Matar el proceso (reemplaza PID con el número que obtuviste)
taskkill /PID <PID> /F
```

### Error: Tests fallan

**Solución:**
```powershell
# Limpiar y recompilar
.\mvnw.cmd clean install
```

---

## 📚 Comandos Rápidos de Referencia

| Comando | Descripción |
|---------|-------------|
| `.\mvnw.cmd clean` | Limpiar el proyecto |
| `.\mvnw.cmd compile` | Solo compilar |
| `.\mvnw.cmd test` | Ejecutar tests |
| `.\mvnw.cmd package` | Compilar y empaquetar |
| `.\mvnw.cmd spring-boot:run` | Ejecutar la aplicación |
| `.\mvnw.cmd clean install` | Compilar todo e instalar |
| `.\mvnw.cmd dependency:tree` | Ver dependencias |

---

## 🎯 Ejemplo Completo de Inicio

```powershell
# 1. Abrir PowerShell y navegar al proyecto
cd "C:\Users\Alejandro Garcia\Documents\playlist-api"

# 2. Configurar Java
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# 3. Compilar (primera vez)
.\mvnw.cmd clean install

# 4. Ejecutar
.\mvnw.cmd spring-boot:run

# 5. En otra terminal o Postman, probar la API
# GET http://localhost:8080/lists
# Usuario: user, Password: password
```

---

## 🌐 Acceder a la Aplicación

Una vez que veas el mensaje:
```
Started PlaylistApiApplication in X seconds
```

Puedes acceder a:

1. **API REST:** `http://localhost:8080/lists`
2. **H2 Console:** `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:playlistdb`
   - User: `sa`
   - Password: (vacío)

---

## 💡 Tips Útiles

### Ejecutar en segundo plano (background)

```powershell
# Iniciar en background (requiere Start-Process)
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd 'C:\Users\Alejandro Garcia\Documents\playlist-api'; .\mvnw.cmd spring-boot:run"
```

### Ver logs en tiempo real

Los logs se muestran automáticamente en la consola donde ejecutaste `spring-boot:run`

### Hot reload durante desarrollo

Spring Boot DevTools está incluido, los cambios en el código se recargan automáticamente.

---

## 📖 Recursos Adicionales

- **README.md** - Documentación general del proyecto
- **GUIA_POSTMAN.md** - Guía para probar con Postman
- **Playlist-API.postman_collection.json** - Colección de Postman lista para importar

---

¡Tu proyecto está listo para compilar y ejecutar! 🎉

