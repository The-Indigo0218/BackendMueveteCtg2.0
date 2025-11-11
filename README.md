# Backend - Muévete CTG (Cartagena)

Este es el backend oficial para el proyecto de la Hackatón "Muévete CTG". Es una API REST construida con Java y Spring Boot que gestiona toda la lógica de negocio,  incluyendo el cálculo de rutas inteligentes, el sistema de reportes ciudadanos y la gamificación.

## Tecnologías Utilizadas

- Java 17+
- Spring Boot
- Maven
- TomTom API
- Postman (para pruebas)

## Puesta en Marcha (Setup)

Sigue estos pasos para tener el servidor backend corriendo en tu máquina local.

### 1. Prerrequisitos

- Java Development Kit (JDK) 17 o superior  
- Maven  
- Postman (recomendado)

### 2. Configuración de la Clave de API

La aplicación requiere una clave de API de TomTom para funcionar. Esta clave no está incluida en el repositorio.

1. Navega a `src/main/resources/`
2. Crea un archivo llamado `application-dev.properties`
3. Agrega la siguiente línea reemplazando el valor con una clave válida:

tomtom.api.key=TU_CLAVE_SECRETA_DE_TOMTOM

El archivo `application.properties` ya está configurado para habilitar el perfil `dev`.

### 3. Ejecutar la Aplicación

Desde la raíz del proyecto (`backend/`), ejecuta:

./mvnw spring-boot:run

El servidor se iniciará en el puerto 8080 si todo está correcto.

## Documentación de la API

Todos los endpoints están disponibles bajo el prefijo:

http://localhost:8080

---

## RoutingController

Gestiona el cálculo de rutas inteligentes.

### POST `/api/routes`

Calcula una "Ruta Normal" (sin bloqueos) y una "Ruta Inteligente" (considerando los reportes de alto impacto).

Body:
{
  "origin": "10.422,-75.539",
  "destination": "10.395,-75.483"
}

Respuesta:
{
  "standardRouteData": "{...JSON de la ruta normal...}",
  "smartRouteData": "{...JSON de la ruta que evita el bloqueo...}",
  "offerIncentive": true,
  "rewardPoints": 15
}

---

## ReportController

Gestiona la creación y visualización de reportes de incidentes.

### GET `/api/reports/active`

Obtiene todos los reportes que no están en estado "Solucionado".

Respuesta:
[
  {
    "id": "ESC1",
    "location": "Bloqueo en Av. Pedro de Heredia, cerca del Pie de la Popa",
    "latitude": 10.42,
    "longitude": -75.535,
    "issue": "Manifestación bloqueando la vía",
    "impact": "Alto",
    "status": "Pendiente",
    "dattAgents": []
  }
]

### POST `/api/reports`

Crea un nuevo reporte.

Body:
{
  "location": "Centro, Calle de la Moneda",
  "latitude": 10.425,
  "longitude": -75.550,
  "issue": "Vehículo mal estacionado",
  "impact": "Medio",
  "status": "Pendiente",
  "dattAgents": []
}

Respuesta:
{
  "id": "e8a3b1c4-7d5e-4f6a-8c1b-2d3e4f5a6b7c",
  "location": "Centro, Calle de la Moneda",
  "latitude": 10.425,
  "longitude": -75.550,
  "issue": "Vehículo mal estacionado",
  "impact": "Medio",
  "status": "Pendiente",
  "dattAgents": []
}

### PUT `/api/reports/{id}/status`

Actualiza el estado de un reporte.

Body:
{
  "status": "Activo"
}

---

## UserController

Gestiona operaciones relacionadas con los usuarios.

### POST `/api/users/{id}/claim-points`

Permite a un usuario reclamar puntos.

Body:
{
  "points": 15
}

Respuesta:
{
  "id": "U001",
  "cedula": "112233",
  "name": "Lucia",
  "lastname": "Gomez",
  "age": 28,
  "email": "lucia@email.com",
  "phone": "3001234567",
  "points": 65
}

---

## DattAgentController

Gestiona acciones de los agentes de tránsito.

### POST `/api/reports/{reportId}/assign/{agentId}`

Asigna un agente a un reporte.

Respuesta:
{
  "id": "ESC1",
  "location": "Bloqueo en Av. Pedro de Heredia...",
  "latitude": 10.42,
  "longitude": -75.535,
  "issue": "Manifestación bloqueando la vía",
  "impact": "Alto",
  "status": "Pendiente",
  "dattAgents": [
    {
      "id": "A001",
      "cedula": "12345",
      "name": "Carlos",
      "lastname": "Rojas",
      "inService": true
    }
  ]
}
