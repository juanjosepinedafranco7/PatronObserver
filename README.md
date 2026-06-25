# Patrón Observer — Sistema de Gestión Académica

Proyecto Spring Boot que implementa el patrón de diseño **Observer (Observador)** en un sistema de notificaciones académicas.

---

## Tecnologías

- Java 17
- Spring Boot 3.2.0
- Maven

---

## Estructura del proyecto

```
src/main/java/com/observer/demo/
├── ObserverDemoApplication.java     → Clase principal
├── observer/
│   ├── EstudianteObserver.java      → Interfaz Observer
│   └── Estudiante.java              → Observador Concreto
├── subject/
│   └── PublicadorNotas.java         → Sujeto (Subject)
├── controller/
│   └── NotasController.java         → Controlador REST
└── dto/
    ├── PublicacionRequestDTO.java   → DTO de entrada
    └── PublicacionResponseDTO.java  → DTO de salida
```

---

## Cómo ejecutar

```bash
mvn spring-boot:run
```

El servidor inicia en `http://localhost:8080`.

---

## Endpoints

### GET /api/notas/publicar

Ejecuta una demo con datos por defecto (Juan, María, Carlos).

**Respuesta:**
```json
{
  "mensaje": "Notificaciones enviadas correctamente",
  "totalNotificados": 3,
  "estudiantesNotificados": ["Juan", "María", "Carlos"]
}
```

---

### POST /api/notas/publicar

Publica una nota con mensaje y lista de estudiantes personalizados.

**Body (JSON):**
```json
{
  "mensaje": "Parcial de Programación II — Nota disponible",
  "estudiantes": ["Ana", "Luis", "Sofía"]
}
```

**Respuesta:**
```json
{
  "mensaje": "Notificaciones enviadas correctamente",
  "totalNotificados": 3,
  "estudiantesNotificados": ["Ana", "Luis", "Sofía"]
}
```

---

## Pruebas

```bash
mvn test
```

---

## Flujo del patrón Observer

```
Docente publica nota
        ↓
NotasController (REST)
        ↓
PublicadorNotas.publicarNota()
        ↓
EstudianteObserver.actualizar()  →  Estudiante "Juan"
                                 →  Estudiante "María"
                                 →  Estudiante "Carlos"
```
