# Modelo relacional

```text
Cliente (idCliente PK, Nombre, Apellido, Telefono, Dirección, DNI, NIF)

Paquete (CodPaquete PK, Valor, Tipo, Volumen, Peso, Matrícula FK, idCliente FK, idClienteCli FK)

Camión (Matrícula PK, Modelo AK, Marca, Capacidad de Carga, CodViaje FK)

Viajes (CodViaje PK, Fecha y hora AK, Distancia, Origen, Destino, Duración)

Conducir (DNI PK FK, Matrícula PK FK)

Camionero (DNI PK, NumLicencia AK, Nombre, Apellido)
```

## Relaciones

| Relación | Cardinalidad | Lectura en los dos sentidos |
| --- | --- | --- |
| PAQUETE-CLIENTE | 1:N | El cliente puede enviar o recibir muchos paquetes pero un paquete solo puede ser enviado o recibido por un solo cliente. | 
| CAMIÓN-PAQUETE | 1:N | Un paquete solo puede ser transportado en un camión y un camión puede transportar muchos paquetes. | 
| CAMIÓN-CAMIONERO | N:M | Un camión puede ser conducido por más de un camionero y un camionero puede conducir más de un camión. | 
| VIAJES-CAMIÓN | 1:N | Un camión solo puede hacer un viaje pero un viaje puede hacerlo más de un camión. | 

## Transformación desde el modelo E-R

* La relación N:M entre `Camión` y `Camionero` se convierte en la tabla **Conducir**.
* En las relaciones 1:N (`Transportar`, `Recorrer`, `Enviado` y `Recibido`), la clave primaria del lado 1 pasa como clave foránea (`FK`) al lado N.
* Al haber dos relaciones entre `Cliente` y `Paquete` (enviar y recibir), la clave `idCliente` pasa dos veces a `Paquete` (`idCliente` e `idClienteCli`).
* Las entidades hijas `Empresa` y `Particular` se juntan dentro de la tabla `Cliente` añadiendo los campos `NIF` y `DNI`.

## Diagrama

```mermaid
erDiagram
    CLIENTE ||--o{ PAQUETE : "enviado / recibido"
    CAMION ||--o{ PAQUETE : transporta
    VIAJES ||--o{ CAMION : recorre
    CAMIONERO ||--o{ CONDUCIR : participa
    CAMION ||--o{ CONDUCIR : es_conducido

    CLIENTE {
        int idCliente PK
        varchar Nombre
        varchar Apellido
        varchar Telefono
        varchar Direccion
        varchar DNI
        varchar NIF
    }

    PAQUETE {
        int CodPaquete PK
        decimal Valor
        varchar Tipo
        decimal Volumen
        decimal Peso
        varchar Matricula FK
        int idCliente FK
        int idClienteCli FK
    }

    CAMION {
        varchar Matricula PK
        varchar Modelo UK
        varchar Marca
        decimal Capacidad_de_Carga
        int CodViaje FK
    }

    VIAJES {
        int CodViaje PK
        datetime Fecha_y_hora UK
        decimal Distancia
        varchar Origen
        varchar Destino
        time Duracion
    }

    CAMIONERO {
        varchar DNI PK
        varchar NumLicencia UK
        varchar Nombre
        varchar Apellido
    }

    CONDUCIR {
        varchar DNI PK, FK
        varchar Matricula PK, FK
    }
```
