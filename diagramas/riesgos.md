```SQL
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
```
