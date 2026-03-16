```mermaid
---
config:
  theme: base
  layout: elk
---
graph TD
    subgraph "Capa de Presentación"
        A[Frontend Web / App] --> B(API Gateway)
    end

    subgraph "Capa de Servicios (Microservicios)"
        B --> C(Servicio Pólizas)
        B --> D(Servicio Riesgos)

        C -- "Publica Eventos" --> E[Message Broker<br/>RabbitMQ]
        D -- "Publica Eventos" --> E

        F(Servicio Notificaciones) -- "Consume Eventos" --> E
        I(Adapter CORE Legado)

        N[Scheduler Renovaciones] --> C
    end

    subgraph "Capa de Datos"
        C --> G[(BD Pólizas)]
        D --> H[(BD Riesgos)]
        F --> M[(BD Notificaciones)]
        I --> O[(BD Sync Log)]
    end

    subgraph "Capa de Integración"
        C -- "Llamada Síncrona" --> I
        D -- "Llamada Síncrona" --> I
        I --> J[Sistema CORE<br/>Weblogic]
    end

    subgraph "Observabilidad"
        K(Logs: ELK) -.-> C
        K -.-> D
        K -.-> F
        K -.-> I
        L(Métricas: Prometheus) -.-> C
        L -.-> D
        L -.-> F
    end

    style J fill:#ffe6f0,stroke:#333,stroke-width:2px
    style I fill:#e0e0ff,stroke:#333,stroke-width:2px
```
