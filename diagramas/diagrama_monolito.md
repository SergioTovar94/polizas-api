```SQL
Table persona {
id uuid [pk]
documento varchar (20)
apellidos varchar (100)
nombres varchar (100)
tipo_persona tipo_persona
telefono varchar
email varchar
fecha_creacion datetime
}

Table poliza {
  id uuid [pk]
  numero_poliza varchar [unique, not null]
  tipo tipo_poliza [not null]
  estado estado_poliza [not null]
  fecha_inicio date [not null]
  fecha_fin date [not null]
  meses_vigencia int
  canon_mensual decimal [not null]
  prima decimal [not null]
  fecha_creacion timestamp
  fecha_renovacion timestamp
  }

Table poliza_persona {
  id uuid [pk]
  id_poliza uuid
  id_persona uuid
  rol rol_persona
}

Table renovacion {
  id uuid [pk]
  id_poliza uuid
  fecha_renovacion date
  ipc_aplicado decimal
  nuevo_canon decimal
  nueva_prima decimal
  estado estado_renovacion
}

Enum estado_renovacion {
  EXITOSA
  PENDIENTE
  FALLIDA
}

Enum tipo_poliza {
  INDIVIDUAL
  COLECTIVA
}

Enum estado_poliza {
  ACTIVA
  CANCELADA
  VENCIDA
  RENOVADA
}

Enum rol_persona {
  TOMADOR
  ASEGURADO
  BENEFICIARIO
}

Enum tipo_persona {
  NATURAL
  JURIDICA
}

Table tipo_riesgo {
id uuid [pk]
nombre VARCHAR(100)
descripcion TEXT
}

Table riesgo {
id uuid [pk]
tipo_riesgo_id int
poliza_id UUID [not null]
fecha_asociacion TIMESTAMP [not null, default: `now()`]
fecha_eliminacion TIMESTAMP
 }

Ref: riesgo.tipo_riesgo_id > tipo_riesgo.id
Ref: poliza_persona.id_poliza > poliza.id
Ref: renovacion.id_poliza > poliza.id
Ref: poliza_persona.id_persona > persona.id
Ref: riesgo.poliza_id > poliza.id
```
