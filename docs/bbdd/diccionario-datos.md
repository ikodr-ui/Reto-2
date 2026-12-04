# Diccionario de datos

<!-- LAB 03: una sección por cada tabla de la base de datos, con TODAS sus
     columnas. El ejemplo es genérico: sustituidlo por vuestras tablas. -->

## Tabla `Cliente`

Guarda las personas registradas en la aplicación.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idCliente | INT | No | PK |  | Identificador único |
| nombre | VARCHAR(50) | No | | | Nombre completo |
| apellido | VARCHAR(150) | No | |  | El apellido del cliente |
| Telefono | VARCHAR(20) | No | |  | Telefono del cliente |
| Direccion | VARCHAR (100) | No | | |Direccion del cliente|
| 

## Tabla `reserva`

<Qué guarda esta tabla.>

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_reserva | INT | No | PK | AUTO_INCREMENT | Identificador único |
| fecha | DATE | No | | | <...> |
| id_usuario | INT | No | FK → usuario.id_usuario | ON DELETE RESTRICT | Usuario que hace la reserva |

## Tabla `<...>`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| | | | | | |
