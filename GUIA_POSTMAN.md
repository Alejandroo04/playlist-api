# 📮 Guía Paso a Paso: Probar la API con Postman

## 🎯 Opción 1: Importar la Colección (MÁS FÁCIL)

### Paso 1: Importar el archivo de colección
1. Abre **Postman**
2. Haz clic en el botón **"Import"** (esquina superior izquierda)
3. Arrastra el archivo `Playlist-API.postman_collection.json` o haz clic en **"Upload Files"**
4. Selecciona el archivo `Playlist-API.postman_collection.json` que está en la carpeta del proyecto
5. Haz clic en **"Import"**

### Paso 2: Usar las peticiones
1. En el panel izquierdo, verás la colección **"Playlist API"** con 6 peticiones
2. Haz clic en cualquier petición para abrirla
3. Haz clic en el botón **"Send"** para ejecutar la petición
4. La respuesta aparecerá en la parte inferior

### Paso 3: Orden recomendado de pruebas
1. **"1. Crear Lista de Reproducción"** - Crea una lista
2. **"2. Obtener Todas las Listas"** - Verifica que se creó
3. **"3. Obtener Lista por Nombre"** - Obtiene la lista específica
4. **"6. Crear Lista Rock Classics"** - Crea otra lista
5. **"2. Obtener Todas las Listas"** - Verifica que hay 2 listas
6. **"4. Eliminar Lista"** - Elimina una lista
7. **"5. Crear Lista con Nombre Vacío"** - Prueba el error 400

---

## 🎯 Opción 2: Crear las Peticiones Manualmente

### 1️⃣ CREAR UNA LISTA DE REPRODUCCIÓN

#### Configuración:
- **Método**: `POST`
- **URL**: `http://localhost:8080/lists`

#### Pestaña "Authorization":
1. Selecciona **Type**: `Basic Auth`
2. **Username**: `user`
3. **Password**: `password`

#### Pestaña "Headers":
```
Content-Type: application/json
```

#### Pestaña "Body":
1. Selecciona **"raw"**
2. Selecciona **"JSON"** en el dropdown
3. Pega este contenido:

```json
{
  "nombre": "Mi Playlist Favorita",
  "descripcion": "Las mejores canciones de todos los tiempos",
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
    },
    {
      "titulo": "Billie Jean",
      "artista": "Michael Jackson",
      "album": "Thriller",
      "anno": "1982",
      "genero": "Pop"
    }
  ]
}
```

#### Resultado Esperado:
- **Status**: `201 Created`
- **Headers**: `Location: http://localhost:8080/lists/Mi Playlist Favorita`
- **Body**: JSON con la lista creada incluyendo el ID

---

### 2️⃣ OBTENER TODAS LAS LISTAS

#### Configuración:
- **Método**: `GET`
- **URL**: `http://localhost:8080/lists`

#### Pestaña "Authorization":
1. **Type**: `Basic Auth`
2. **Username**: `user`
3. **Password**: `password`

#### Resultado Esperado:
- **Status**: `200 OK`
- **Body**: Array JSON con todas las listas

```json
[
  {
    "id": 1,
    "nombre": "Mi Playlist Favorita",
    "descripcion": "Las mejores canciones de todos los tiempos",
    "canciones": [...]
  }
]
```

---

### 3️⃣ OBTENER UNA LISTA ESPECÍFICA

#### Configuración:
- **Método**: `GET`
- **URL**: `http://localhost:8080/lists/Mi Playlist Favorita`
  
  ⚠️ **Importante**: El nombre debe coincidir exactamente con el nombre de la lista creada

#### Pestaña "Authorization":
1. **Type**: `Basic Auth`
2. **Username**: `user`
3. **Password**: `password`

#### Resultado Esperado:
- **Status**: `200 OK`
- **Body**: JSON con la lista específica

---

### 4️⃣ ELIMINAR UNA LISTA

#### Configuración:
- **Método**: `DELETE`
- **URL**: `http://localhost:8080/lists/Mi Playlist Favorita`

#### Pestaña "Authorization":
1. **Type**: `Basic Auth`
2. **Username**: `user`
3. **Password**: `password`

#### Resultado Esperado:
- **Status**: `204 No Content`
- **Body**: Vacío (sin contenido)

---

## 🧪 Pruebas de Validación

### Probar Error 400 - Bad Request (Nombre Vacío)

#### Configuración:
- **Método**: `POST`
- **URL**: `http://localhost:8080/lists`
- **Authorization**: Basic Auth (user/password)
- **Body**:

```json
{
  "nombre": "",
  "descripcion": "Esta petición debe fallar",
  "canciones": []
}
```

#### Resultado Esperado:
- **Status**: `400 Bad Request`
- **Body**:
```json
{
  "error": "El nombre de la lista no es válido (ej: null) debe devolver un error '400 Bad Request'"
}
```

---

### Probar Error 404 - Not Found

#### Configuración:
- **Método**: `GET`
- **URL**: `http://localhost:8080/lists/Lista Inexistente`
- **Authorization**: Basic Auth (user/password)

#### Resultado Esperado:
- **Status**: `404 Not Found`
- **Body**:
```json
{
  "error": "Si la lista no existe, debe devolver un '404 Not Found'"
}
```

---

## 📊 Tips de Postman

### 1. Ver la Respuesta Completa
- **Body**: Contenido de la respuesta
- **Headers**: Cabeceras HTTP (busca `Location` en POST exitoso)
- **Status**: Código de estado HTTP

### 2. Organizar Peticiones
- Crea una **Collection** nueva: Clic en "New" → "Collection"
- Nombra la colección: "Playlist API"
- Arrastra las peticiones a la colección

### 3. Guardar las Peticiones
- Después de configurar una petición, haz clic en **"Save"**
- Dale un nombre descriptivo
- Selecciona o crea una colección

### 4. Variables de Entorno (Opcional)
Puedes crear variables para no escribir siempre `http://localhost:8080`:

1. Clic en el ícono de ⚙️ (esquina superior derecha)
2. Clic en **"Add"** en Environments
3. Nombre: `Playlist API Local`
4. Agrega variable:
   - **Variable**: `base_url`
   - **Initial Value**: `http://localhost:8080`
   - **Current Value**: `http://localhost:8080`
5. Guarda el environment
6. Selecciona el environment en el dropdown superior

Luego usa en las URLs: `{{base_url}}/lists`

---

## 🔍 Verificar que la Aplicación Está Corriendo

Antes de probar, asegúrate de que:
1. ✅ La aplicación Spring Boot está ejecutándose
2. ✅ Ves el mensaje: `Started PlaylistApiApplication in X seconds`
3. ✅ No hay errores en la consola

Si la aplicación no está corriendo:
```powershell
cd "C:\Users\Alejandro Garcia\Documents\playlist-api"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-21"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
.\mvnw.cmd spring-boot:run
```

---

## 📝 Ejemplos de Escenarios de Prueba

### Escenario 1: Crear y Consultar
1. POST → Crear "Lista de Rock"
2. GET all → Verificar que aparece
3. GET by name → "Lista de Rock"
4. Verificar que los datos coinciden

### Escenario 2: Crear Múltiples Listas
1. POST → Crear "Lista 1"
2. POST → Crear "Lista 2"
3. POST → Crear "Lista 3"
4. GET all → Verificar que hay 3 listas

### Escenario 3: Eliminar y Verificar
1. POST → Crear "Lista Temporal"
2. GET all → Verificar que existe
3. DELETE → "Lista Temporal"
4. GET all → Verificar que ya no existe
5. GET by name → "Lista Temporal" (debe dar 404)

---

## ❓ Solución de Problemas

### Error: "Could not get any response"
- ✅ Verifica que la aplicación esté corriendo
- ✅ Verifica la URL: `http://localhost:8080/lists`
- ✅ No uses `https://`

### Error: "401 Unauthorized"
- ✅ Verifica que la autenticación esté configurada
- ✅ Username: `user`, Password: `password`
- ✅ Type debe ser "Basic Auth"

### Error: "404 Not Found" en POST
- ✅ Verifica la URL: debe ser `/lists` (sin nombre)
- ✅ Verifica el método: debe ser POST

### Error: "400 Bad Request"
- ✅ Verifica que el body sea JSON válido
- ✅ Verifica que el nombre no esté vacío
- ✅ Verifica el header `Content-Type: application/json`

---

## 🎉 ¡Listo para Probar!

Ya tienes todo configurado. Abre Postman e importa la colección para empezar a probar la API inmediatamente.

**Archivo de colección**: `Playlist-API.postman_collection.json`
{
	"info": {
		"_postman_id": "playlist-api-collection",
		"name": "Playlist API",
		"description": "Colección de peticiones para probar la API de Playlist",
		"schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
	},
	"item": [
		{
			"name": "1. Crear Lista de Reproducción",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "POST",
				"header": [
					{
						"key": "Content-Type",
						"value": "application/json",
						"type": "text"
					}
				],
				"body": {
					"mode": "raw",
					"raw": "{\n  \"nombre\": \"Lista 1\",\n  \"descripcion\": \"Lista de canciones de Spotify\",\n  \"canciones\": [\n    {\n      \"titulo\": \"Bohemian Rhapsody\",\n      \"artista\": \"Queen\",\n      \"album\": \"A Night at the Opera\",\n      \"anno\": \"1975\",\n      \"genero\": \"Rock\"\n    },\n    {\n      \"titulo\": \"Imagine\",\n      \"artista\": \"John Lennon\",\n      \"album\": \"Imagine\",\n      \"anno\": \"1971\",\n      \"genero\": \"Rock\"\n    }\n  ]\n}"
				},
				"url": {
					"raw": "http://localhost:8080/lists",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists"
					]
				},
				"description": "Crea una nueva lista de reproducción con canciones. Devuelve 201 Created si es exitoso."
			},
			"response": []
		},
		{
			"name": "2. Obtener Todas las Listas",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "GET",
				"header": [],
				"url": {
					"raw": "http://localhost:8080/lists",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists"
					]
				},
				"description": "Obtiene todas las listas de reproducción existentes."
			},
			"response": []
		},
		{
			"name": "3. Obtener Lista por Nombre",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "GET",
				"header": [],
				"url": {
					"raw": "http://localhost:8080/lists/Lista 1",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists",
						"Lista 1"
					]
				},
				"description": "Obtiene una lista específica por su nombre. Devuelve 404 si no existe."
			},
			"response": []
		},
		{
			"name": "4. Eliminar Lista",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "DELETE",
				"header": [],
				"url": {
					"raw": "http://localhost:8080/lists/Lista 1",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists",
						"Lista 1"
					]
				},
				"description": "Elimina una lista de reproducción. Devuelve 204 No Content si es exitoso, 404 si no existe."
			},
			"response": []
		},
		{
			"name": "5. Crear Lista con Nombre Vacío (Error 400)",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "POST",
				"header": [
					{
						"key": "Content-Type",
						"value": "application/json",
						"type": "text"
					}
				],
				"body": {
					"mode": "raw",
					"raw": "{\n  \"nombre\": \"\",\n  \"descripcion\": \"Esta petición debe fallar\",\n  \"canciones\": []\n}"
				},
				"url": {
					"raw": "http://localhost:8080/lists",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists"
					]
				},
				"description": "Prueba de validación: Debe devolver 400 Bad Request porque el nombre es vacío."
			},
			"response": []
		},
		{
			"name": "6. Crear Lista Rock Classics",
			"request": {
				"auth": {
					"type": "basic",
					"basic": [
						{
							"key": "password",
							"value": "password",
							"type": "string"
						},
						{
							"key": "username",
							"value": "user",
							"type": "string"
						}
					]
				},
				"method": "POST",
				"header": [
					{
						"key": "Content-Type",
						"value": "application/json",
						"type": "text"
					}
				],
				"body": {
					"mode": "raw",
					"raw": "{\n  \"nombre\": \"Rock Classics\",\n  \"descripcion\": \"Las mejores canciones de rock de todos los tiempos\",\n  \"canciones\": [\n    {\n      \"titulo\": \"Stairway to Heaven\",\n      \"artista\": \"Led Zeppelin\",\n      \"album\": \"Led Zeppelin IV\",\n      \"anno\": \"1971\",\n      \"genero\": \"Rock\"\n    },\n    {\n      \"titulo\": \"Hotel California\",\n      \"artista\": \"Eagles\",\n      \"album\": \"Hotel California\",\n      \"anno\": \"1976\",\n      \"genero\": \"Rock\"\n    },\n    {\n      \"titulo\": \"Smoke on the Water\",\n      \"artista\": \"Deep Purple\",\n      \"album\": \"Machine Head\",\n      \"anno\": \"1972\",\n      \"genero\": \"Rock\"\n    }\n  ]\n}"
				},
				"url": {
					"raw": "http://localhost:8080/lists",
					"protocol": "http",
					"host": [
						"localhost"
					],
					"port": "8080",
					"path": [
						"lists"
					]
				},
				"description": "Crea una lista con clásicos del rock."
			},
			"response": []
		}
	]
}

