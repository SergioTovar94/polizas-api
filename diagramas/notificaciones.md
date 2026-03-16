```SQL
Table notificacion {
  id UUID [pk]
  poliza_id UUID
  tipo VARCHAR(20) [not null]
  destinatario VARCHAR(200) [not null]
  mensaje TEXT [not null]
  estado VARCHAR(20) [not null]
  fecha_creacion TIMESTAMP [not null, default: `now()`]
  fecha_envio TIMESTAMP
  reintentos INTEGER [default: 0]
  error_log TEXT
}
```
