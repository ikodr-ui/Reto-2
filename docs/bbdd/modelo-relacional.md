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

| Relación | Cardinalidad | Lectura en los dos sentidos |
| --- | --- | --- |
| PAQUETE-CLIENTE | 1:N | Puede enviar o recibir muchos paquetes pero un paquete solo puede ser enviado o recibido por un solo cliente.  | 
| CAMIÓN-PAQUETE | 1:1 | Un paquete solo puede ser transportado en un camión.| 
| CAMIÓN-CAMIONERO | N:M | Puede ser conducido por más de u camionero y un camionero puede conducir más de un camión. | 
| VIAJES-CAMIÓN | 1-N | Un camión solo puede hacer un viaje pero un viaje puede hacerlo más de un camión| 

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
