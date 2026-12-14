# Diccionario de datos

<!-- LAB 03: una sección por cada tabla de la base de datos, con TODAS sus
     columnas. El ejemplo es genérico: sustituidlo por vuestras tablas. -->

## Tabla `Cliente`

Guarda las personas registradas en la aplicación.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| idCliente | INT | No | PK |  | Identificador único |
| nombre | VARCHAR(50) | No | | | Nombre del cliente |
| apellido | VARCHAR(150) | No | |  | El apellido del cliente |
| Telefono | VARCHAR(20) | No | |  | Telefono del cliente |
| Direccion | VARCHAR (100) | No | | |Direccion del cliente|
| DNI | VARCHAR 9 | No | | | Documento Nacional de Identidad |
| NIF | VARCHAR 9 | No | | | Número de Identificación Fiscal |

## Tabla `Viajes`

El recorrido que se hace por cada viaje

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| CodViaje | INT | No | PK |  | El codigo que identifica cada viaje |
| FecharHora | DateTime | No | | |La fecha y hora de la salida. |
| Distancia | DECIMAL 10,2 | No |  |  | La distancia que tiene el viaje |
| Origen | VARCHAR 50 | No | | | Desde donde inicia el recorrido |
| Destino | VARCHAR 50 | No | | | Lugar donde termina el recorrido |
| Duracion | VARCHAR 20 | No | | | Cuanto tiempo dura el viaje |

## Tabla `Camionero`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| DNI | VARCHAR 9 | No | PK |  | Documento Nacional de Identidad del camionero |
| NumLicencia | VARCHAR 50 | No |  | | La licencia de conduccion de camiones del camionero |
| Nombre | VARCHAR(50) | No | | | Nombre del camionero |
| Apellido | VARCHAR(150) | No | |  | El apellido del camionero |

## Tabla `Camion`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| Matricula | VARCHAR 20 | No | PK | | Matricula de cada camion |
| Modelo | VARCHAR 50 | No | | | El Modelo de los camiones |
| Marca | VARCHAR 50 | No | | | La marca de kas que son los camiones |
| CapacidadCarga | Decimal 10,2 | No | | | Cuanto peso puede llevar cada camion |
| CodViaje | INT | No | FK-> Viajes(CodViaje) | | La ruta que hace el camion |

## Tabla `Paquete`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| CodPaquete | INT | No | PK | | El código de cada paquete para poder identificarlo |
| Valor | Decimal 10,2| No | | | Para saber lo que vale cada paquete |
| Tipo | VARCHAR 50 | No | | | | Para saber que tipo de paquete se va a transportar |
| Volumen | Decimal 10,2 | No | | | Para saber cuanto espacio van a ocupar en el camion |
| Peso | Decimal 10,2 | No | | | Para saber cuanto peso va a llevar el camion |
| Matricula | VARCHAR 20 | No | FK->Camion(Matricula) | | Para saber en que camion debe de ir |
| idCliente | INT | No | FK->Cliente(idCliente) | | Para saber en de que cliente es el paquete |
| idClienteCli | INT | No | FK->Cliente(idCliente) | | Para saber en de que cliente es el paquete |

## Tabla `Conducir`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| DNI | VARCHAR 9 | NO | PK / FK-> Camionero(DNI)| | El DNI del camionero que conduce el camion |
| Matricula | VARCHAR 20 | No | PK / FK-> Camion(matricula) | | Es la matricula del camion que se conduce|
