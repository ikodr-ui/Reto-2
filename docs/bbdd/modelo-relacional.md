# Modelo relacional

<!-- LAB 03: una línea por tabla. Marcad la clave primaria con PK y cada clave
     foránea con FK → TABLA.columna. El ejemplo es genérico: sustituidlo. -->

```text
Cliente (idCliente PK, Nombre, Apellido, Telefono, Dirección, DNI, NIF)

Paquete (CodPaquete PK, Valor, Tipo, Volumen, Peso, Matrícula, idCliente FK, idClienteCli FK)

Camión (Matrícula PK, Modelo AK, Marca, Capacidad de Carga, CodViaje FK)

Viajes (CodViaje PK, Fecha y hora AK, Distancia, Origen, Destino, Duración)

Conducir (DNI FK, Matrícula FK)

Camionero (DNI PK, NumLicencia AK, Nombre, Apellido)
```

## Relaciones

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
| --- | --- | --- | --- |
| CLIENTE-PAQUETE | 1:N | Un usuario hace 0 o muchas reservas; cada reserva pertenece a un solo usuario | `ON DELETE RESTRICT`: no se puede borrar un usuario con reservas |
| <...> | <...> | <...> | <...> |

## Transformación desde el modelo E-R

<Qué entidades o relaciones del DER han cambiado al pasar a tablas. Por ejemplo: la relación N:M entre USUARIO y ACTIVIDAD se convierte en la tabla INSCRIPCION.>

## Diagrama (opcional, Mermaid)

<!-- GitHub y GitLab dibujan este bloque. Sustituid el ejemplo o borradlo. -->

```mermaid
erDiagram
    USUARIO ||--o{ RESERVA : realiza
    USUARIO {
        int id_usuario PK
        varchar nombre
        varchar email UK
        date fecha_alta
    }
    RESERVA {
        int id_reserva PK
        date fecha
        int id_usuario FK
    }
```
