# SistemaGestionAbarrotes 🧾

<p align="center">
  <img src="Docs/imagenes/banner-abarrotes.svg" alt="Sistema de Gestión de Abarrotes" width="100%">
</p>

Aplicación de escritorio en Java para que una tienda de abarrotes gestione su inventario, ventas, clientes, promociones y reportes. Tiene dos interfaces: una gráfica (JavaFX) y una de consola, y guarda los datos en una base SQLite local.

Este repositorio es el **proyecto integrador de Construcción de Software (Equipo 3, FMAT-UADY)**: tomamos el sistema original y lo **refactorizamos sin cambiar su comportamiento**, aplicando las técnicas vistas en el curso. La versión de partida está guardada en la etiqueta [`v1.0-original`](../../tree/v1.0-original) para poder comparar.

## Equipo 3

| Integrante                       | Unidad que coordina                                                     |
| -------------------------------- | ----------------------------------------------------------------------- |
| Luis Adrian Villanueva Valdivia  | Grandes refactorizaciones y manejo de la generalización · Git y tablero |
| Oswaldo Castillo Machado         | Simplificación de expresiones condicionales · pruebas                   |
| Paola Lizzeth Parra Canche       | Movimiento de funciones entre objetos · diagrama de clases y Javadoc    |
| José Armando Ontiveros Alcocer   | Simplificación de las llamadas a métodos                                |
| Katherine Aolani Ordoñez Pacheco | Organización de datos · matriz de refactorizaciones                     |

**Docente:** Daniel Fernando Baas Colonia

### Autores del sistema original

Diego Barak Cerón Rodríguez, Oscar de la Rosa García, Miranda Gissel Rodríguez Shiu, Jarib Alberto Novelo Hernández y Christian Alexander Vargas Llanes ([repositorio original](https://github.com/Diego-Ceron/SistemaGestionAbarrotes)).

## Entregas

| Entrega | Fecha       | Contenido                                                                                    | Versión                               |
| ------- | ----------- | -------------------------------------------------------------------------------------------- | ------------------------------------- |
| 1       | 19 nov 2026 | Especificación de requisitos (ERS, IEEE 830): RF-01 a RF-18 y RNF-01 a RNF-06                | —                                     |
| 2       | 24 nov 2026 | Matriz de _code smells_, pruebas de caracterización y diagrama de clases del sistema actual  | [`v1.1.0`](../../releases/tag/v1.1.0) |
| 3       | 3 dic 2026  | Refactorizaciones aplicadas, pruebas, Javadoc y diagrama de clases del sistema refactorizado | `v2.0.0` (en curso)                   |

### Entrega 3: estado de la refactorización

El registro completo de los 62 _code smells_ detectados, la técnica de cada uno y su estado está en [`Docs/matriz-refactorizaciones.md`](Docs/matriz-refactorizaciones.md). Ya están fusionadas en `develop`:

| ID     | Técnica                            | Qué cambió                                                                                                                                                                                                         | PR          |
| ------ | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------- |
| GRA-01 | Separar dominio de la presentación | `JavaFXApp` ya no tiene lógica de negocio: cada pestaña pasó a su propia vista en `ui/` (`ClientesPane`, `InventarioPane`, `VentasPane`, `PromocionesPane`, `ReportesPane`) y las reglas van por los controladores | #110 a #114 |
| GRA-02 | Separar dominio de la presentación | Las vistas de consola (`MainView`, `VentaView`) piden y muestran datos; las operaciones pasan por los controladores en lugar de llamar a los DAO                                                                   | #111 a #114 |
| MOV-01 | Mover método                       | El subtotal de un renglón se calcula en `ProductoModel`                                                                                                                                                            | #115        |
| MOV-02 | Mover método                       | El total de la venta se calcula en `VentaModel`                                                                                                                                                                    | #115        |
| MOV-09 | Mover método                       | `ProductoModel.copiarConCantidad()` reemplaza el código repetido que copiaba un producto al carrito                                                                                                                | #115        |
| MOV-08 | Mover método                       | La búsqueda de un producto por ID va al DAO, en lugar de traer todos y filtrar                                                                                                                                     | #116        |
| MOV-10 | Ocultar delegado                   | El DAO de productos ofrece la búsqueda y oculta `BuscarProductoService`                                                                                                                                            | #116        |

Las demás refactorizaciones elegidas por cada integrante se van agregando a esta tabla conforme se fusionan.

## Cómo compilar y ejecutar

**Requisitos:** Java (JDK) 17 y Maven 3.9 o superior. JavaFX 20.0.2, JUnit 5 y el driver de SQLite los descarga Maven.

Todos los comandos se corren desde la carpeta `sistema-caja/`, que es donde está el `pom.xml`:

```bash
cd sistema-caja
mvn clean compile      # compilar
mvn test               # correr las pruebas
mvn javafx:run         # abrir la interfaz gráfica
```

- **Interfaz de consola:** ejecutar la clase `com.tienda.App` con el argumento `cli` (por ejemplo, desde el IDE).
- **Base de datos:** `data/tienda.db`, con el esquema en `data/schema.sql`. Al arrancar, `App` crea las tablas si no existen.
- ⚠️ El `pom.xml` fija `javafx.platform = win`, así que la interfaz gráfica se prueba en Windows. `mvn compile` y `mvn test` funcionan en cualquier sistema.

### Pruebas

Hay 14 pruebas JUnit: las 10 pruebas de caracterización (2 por integrante, una pareja por módulo) y 4 ejemplos de la base de pruebas. Sirven para comprobar que el sistema hace lo mismo antes y después de cada refactorización.

- Las pruebas trabajan sobre una copia de la base en `target/test-run/` y **no modifican** `data/tienda.db`.
- Córrelas con Maven (`mvn test`), no con el botón de pruebas del IDE: el IDE puede usar otra carpeta de trabajo y escribir en la base real.
- La evidencia de cada entrega está en [`Docs/pruebas/`](Docs/pruebas/).

## Estructura del repositorio

```
├── README.md
├── .github/pull_request_template.md   # plantilla de PR
├── Docs/
│   ├── convenciones.md                # reglas del equipo: ramas, commits, PR, revisión
│   ├── planeacion.md                  # issues, responsables, dependencias y calendario
│   ├── matriz-refactorizaciones.md    # code smells detectados y técnica aplicada
│   ├── DiagramaClases_Equipo3.pdf     # diagrama de clases (Entrega 2, sistema actual)
│   ├── pruebas/                       # evidencia de pruebas por entrega
│   └── uml/                           # diagramas del proyecto original (imágenes y Astah)
└── sistema-caja/
    ├── pom.xml
    ├── data/                          # schema.sql y tienda.db
    └── src/
        ├── main/java/com/tienda/
        │   ├── App.java               # punto de entrada (gráfica o consola con "cli")
        │   ├── cliente/               # modelo, DAO, controlador y vista de consola
        │   ├── inventario/
        │   ├── producto/
        │   ├── venta/
        │   ├── promocion/
        │   ├── reporte/
        │   ├── metodoPago/            # IMetodoPago, PagoEfectivo, PagoTarjeta
        │   ├── ui/                    # JavaFXApp, MainView (consola) y una vista *Pane por pestaña
        │   └── util/                  # ConexionDB
        └── test/java/com/tienda/      # pruebas JUnit, en el mismo paquete que la clase que prueban
```

## Cómo trabajamos

- `main` solo recibe `develop` en cada entrega (`v1.1.0`, `v2.0.0`). `develop` es la rama de integración.
- Cada issue se trabaja en su rama, `tipo/iss-XX-descripcion`, y entra a `develop` por PR con una aprobación y _squash merge_.
- Commits: `tipo: descripción en imperativo (iss-XX)`.
- Las reglas completas están en [`Docs/convenciones.md`](Docs/convenciones.md).

## Requisitos 📌

La ERS del equipo reorganiza los requisitos del proyecto original en **RF-01 a RF-18** y **RNF-01 a RNF-06**, y aclara cómo funciona hoy cada uno. Esos son los identificadores que usan la matriz, las pruebas y los PR. Abajo quedan los requisitos tal como los escribió el equipo original, que son el origen de la ERS.

<details>
<summary><b>Requisitos funcionales del proyecto original</b></summary>

### Gestión de inventario

| Num   | Requisito                                                                                                                                                         |
| ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| RF1.1 | El sistema debe permitir registrar nuevos productos en el inventario, incluyendo nombre, código, descripción, precio, cantidad, fecha de vencimiento y proveedor. |
| RF1.2 | El sistema debe permitir actualizar las existencias de los productos disponibles.                                                                                 |
| RF1.3 | El sistema debe permitir eliminar productos obsoletos, dañados o vencidos.                                                                                        |
| RF1.4 | El sistema debe generar alertas automáticas cuando el nivel de inventario de un producto alcance un umbral predefinido.                                           |
| RF1.5 | El sistema debe permitir consultar el historial de movimientos del inventario.                                                                                    |

### Registro de ventas

| Num   | Requisito                                                                                                                  |
| ----- | -------------------------------------------------------------------------------------------------------------------------- |
| RF2.1 | El sistema debe permitir registrar ventas de productos.                                                                    |
| RF2.2 | El sistema debe calcular automáticamente el total de la compra con base en los productos seleccionados.                    |
| RF2.3 | El sistema debe asociar cada venta a un cliente registrado o permitir ventas sin registro de cliente.                      |
| RF2.4 | El sistema debe almacenar un historial de todas las ventas realizadas, incluyendo fecha, productos vendidos y monto total. |
| RF2.5 | El sistema debe generar un comprobante o recibo por venta realizada.                                                       |
| RF2.6 | El sistema debe actualizar automáticamente el inventario después de cada venta.                                            |

### Búsqueda y consulta de productos

| Num   | Requisito                                                                                                                      |
| ----- | ------------------------------------------------------------------------------------------------------------------------------ |
| RF3.1 | El sistema debe permitir buscar productos por nombre, código o categoría.                                                      |
| RF3.2 | El sistema debe mostrar información detallada de cada producto, incluyendo precio, cantidad disponible y fecha de vencimiento. |

### Gestión de clientes

| Num   | Requisito                                                                                                            |
| ----- | -------------------------------------------------------------------------------------------------------------------- |
| RF4.1 | El sistema debe permitir registrar nuevos clientes.                                                                  |
| RF4.2 | El sistema debe permitir gestionar la información de los clientes, incluyendo nombre, dirección y número telefónico. |
| RF4.3 | El sistema debe permitir consultar el historial de compras de cada cliente.                                          |
| RF4.4 | El sistema debe permitir asignar descuentos o beneficios a clientes registrados.                                     |
| RF4.5 | El sistema debe permitir identificar clientes frecuentes.                                                            |

### Gestión de promociones y descuentos

| Num   | Requisito                                                                                            |
| ----- | ---------------------------------------------------------------------------------------------------- |
| RF5.1 | El sistema debe permitir configurar promociones y descuentos en productos específicos.               |
| RF5.2 | El sistema debe aplicar automáticamente los descuentos correspondientes durante el proceso de venta. |

### Gestión de reportes

| Num   | Requisito                                                                                             |
| ----- | ----------------------------------------------------------------------------------------------------- |
| RF6.1 | El sistema debe generar reportes de ventas en diferentes periodos (diario, semanal, mensual y anual). |
| RF6.2 | El sistema debe generar reportes del estado actual del inventario.                                    |
| RF6.3 | El sistema debe generar reportes de análisis de ventas por producto y por categoría.                  |

</details>

<details>
<summary><b>Requisitos no funcionales del proyecto original</b></summary>

| Num  | Requisito                                                                                                             |
| ---- | --------------------------------------------------------------------------------------------------------------------- |
| RNF1 | El sistema debe contar con una interfaz gráfica intuitiva, amigable y fácil de usar.                                  |
| RNF2 | El sistema debe ser accesible para usuarios con conocimientos básicos de informática.                                 |
| RNF3 | El sistema debe responder a consultas y operaciones en un tiempo menor a 2 segundos bajo condiciones normales de uso. |
| RNF4 | El sistema debe estar estructurado de manera modular para facilitar su mantenimiento y futuras mejoras.               |

</details>

## Diagramas UML

- **Diagrama de clases del sistema actual (Entrega 2):** [`Docs/DiagramaClases_Equipo3.pdf`](Docs/DiagramaClases_Equipo3.pdf). La página 2 tiene la trazabilidad de cada clase con RF-01 a RF-18. En la Entrega 3 se actualiza al sistema refactorizado.
- Los diagramas de abajo son **del proyecto original** y describen el sistema antes de la refactorización.

<details>
<summary><b>Diagramas del proyecto original</b></summary>

### Diagrama de casos de uso

![Diagrama de Casos de Uso](Docs/uml/imagenes/DiagramaCasosUso.png)

### Diagrama de clases

![Diagrama de Clases](Docs/uml/imagenes/Diagramamodelos.png)

### Diagrama de clases (base de datos)

![Diagrama de Clases DB](Docs/uml/imagenes/Diagramabasededatos.png)

### Diagrama de clases de venta

![Diagrama de Clases Venta](Docs/uml/imagenes/Diagramavistasycontroladores.png)

### Diagrama de actividad

![Diagrama de Actividad](Docs/uml/imagenes/DiagramaActividadFinal.png)

### Diagrama de estados

![Diagrama de Estados](Docs/uml/imagenes/DiagramaEstados.png)

### Diagrama de comunicación

![Diagrama de Comunicación](Docs/uml/imagenes/DiagramaComunicacion.png)

### Diagrama de secuencia

Está dentro del proyecto de Astah: [`Docs/uml/asta/ProyectoSistemaCaja.asta`](Docs/uml/asta/ProyectoSistemaCaja.asta).

</details>

## Documentos

- [Convenciones del equipo](Docs/convenciones.md)
- [Planeación](Docs/planeacion.md)
- [Matriz de refactorizaciones](Docs/matriz-refactorizaciones.md)
- [Evidencia de pruebas](Docs/pruebas/)
- [Imágenes de diagramas](Docs/uml/imagenes) · [Proyectos de Astah](Docs/uml/asta)
