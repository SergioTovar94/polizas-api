# Polizas API

API REST para la gestión de pólizas de seguros. Este proyecto fue desarrollado como parte de una prueba técnica utilizando Spring Boot.

---

# Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- Hibernate: para mapeo objeto-relacional
- H2 Database: base de datos en memoria para facilidad del proyecto
- Maven: gestión de dependencias
- Lombok: reducir código repetitivo

---

# Arquitectura del proyecto

El proyecto sigue una arquitectura por capas típica en aplicaciones Spring Boot:

```
controller → exposición de endpoints REST
service → lógica de negocio
repository → acceso a datos
entity → entidades JPA
dto → objetos de transferencia de datos divididos en los request y response
exception → manejo global de errores
```

---

# Modelo de dominio

Entidades principales:

- **Poliza**
- **Riesgo**
- **TipoRiesgo**

---

# Cómo ejecutar el proyecto

### Requisitos

- Java 21
- Maven

### Ejecutar la aplicación

mvn spring-boot:run

La aplicación inciará en

http://localhost:8080

# Endpoints expuestos

El proyecto tiene precargadas algunas instancias de riesgos, tipo de riesgos y polizas para facilitar la prueba.

## 1. GET /polizas

Permite listar pólizas por “tipo” y “estado”.

No requiere procedimientos adicionales.

## 2. GET /polizas/{id}/riesgos

El id debe ser extraido del uso de GET /polizas ya que es un UUID

## 3. POST /polizas/{id}/renovar

El id debe ser extraido del uso de GET /polizas ya que es un UUID

Incrementa canon y prima en +IPC. El IPC debe ser suministrado vía body en formato JSON.
Solo es posible renovar si la póliza no está cancelada.

- Estado pasa a “RENOVADA”

```JSON
{
  "ipc": 0.12
}
```

## 4. POST /polizas/{id}/cancelar

El id debe ser extraido del uso de GET /polizas ya que es un UUID
La cancelación de una poliza genera la cancelación de los riesgos asociados a ella

Se desarrollaron otros endpoints adicionales que son soporte de los mencionados anteriormente.

## 5. Mock de sistema CORE POST /core-mock/evento

Header obligatorio:
x-api-key: 123456

Body de ejemplo:

```JSON
{
"evento": "ACTUALIZACION",
"polizaId": 555
}
```

# Diagramas

En la carpeta diagramas se suministran los modelos principales utilizados como base para la realización del ejercicio

# Estructura

```
controller
service
repository
entity
dto
exception
```

# Autor

Sergio Tovar
