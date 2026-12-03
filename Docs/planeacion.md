# Planeación — Entregas 2 y 3

Issues, responsables, dependencias y calendario de la **Entrega 2 (martes 24 de noviembre)** y de la **[Entrega 3 (jueves 3 de diciembre)](#5-entrega-3--versión-final)**. Las reglas de trabajo están en [`convenciones.md`](convenciones.md).

**Qué pide la Entrega 2:** diagrama de clases y ejecución de las pruebas unitarias. Para esta entrega se presentan la matriz de *code smells*, las pruebas del comportamiento actual de las dos interfaces (10 pruebas, 2 por integrante) y el diagrama de clases del sistema actual.

> [!NOTE]
> **Ajuste al plan (23 de noviembre).** La separación de dominio y presentación (#34) y las refactorizaciones de organización de datos y de llamadas a métodos se movieron a la **Entrega 3**. Primero se aseguraron las pruebas de caracterización de ambas interfaces: sin ellas no se puede comprobar que el sistema conserva su comportamiento después de refactorizar. Por eso el diagrama de esta entrega es del **sistema actual** (línea base), y en la Entrega 3 se actualiza al sistema refactorizado.

> Los números `#22` en adelante son los que tienen los issues en GitHub (del #1 al #21 son del plan anterior y están cerrados).

---

## 1. Issues

### Milestone: Entrega 2 — Pruebas, matriz y diagrama

| # | Issue | Responsable | Depende de | Para cuándo |
|---|---|---|---|---|
| #22 | ISS-22 · Pruebas · Preparar la base de pruebas aislada | Oswaldo | — | Dom 22 · 11:00 |
| #23 | ISS-23 · Generalización y grandes refactorizaciones · Detectar code smells en todo el sistema | Luis | — | Dom 22 · 14:00 |
| #24 | ISS-24 · Condicionales · Detectar code smells en todo el sistema | Oswaldo | — | Dom 22 · 14:00 |
| #25 | ISS-25 · Movimiento de funciones · Detectar code smells en todo el sistema | Paola | — | Dom 22 · 14:00 |
| #26 | ISS-26 · Llamadas a métodos · Detectar code smells en todo el sistema | José Armando | — | Dom 22 · 14:00 |
| #27 | ISS-27 · Organización de datos · Detectar code smells en todo el sistema | Katherin | — | Dom 22 · 14:00 |
| #28 | ISS-28 · Pruebas · Caracterizar venta, método de pago y el menú de consola | Luis | #22 | Dom 22 · 23:59 |
| #29 | ISS-29 · Pruebas · Caracterizar el módulo de clientes | Katherin | #22 | Lun 23 · 23:59 |
| #30 | ISS-30 · Pruebas · Caracterizar producto e inventario | José Armando | #22 | Dom 22 · 23:59 |
| #31 | ISS-31 · Pruebas · Caracterizar el módulo de reportes | Paola | #22 | Dom 22 · 23:59 |
| #32 | ISS-32 · Pruebas · Caracterizar el módulo de promociones | Oswaldo | #22 | Lun 23 · 23:59 |
| #33 | ISS-33 · Matriz · Integrar y revisar la detección de las cinco unidades | Katherin | #23 a #27 | Lun 23 · 23:59 |
| #35 | ISS-35 · Diagrama · Hacer el diagrama de clases del sistema actual | Paola | — | Mar 24 · 07:30 |
| #36 | ISS-36 · Entrega 2 · Integrar develop en main y publicar v1.1.0 | Luis | #29, #32, #33, #35 | Mar 24 · 08:00 |
| #37 | ISS-37 · Pruebas · Ejecutar las pruebas y reunir la evidencia de la entrega | Oswaldo | #36 | Mar 24 · 09:00 |
| #38 | ISS-38 · Entrega 2 · Integrar el documento de la entrega | José Armando | #35, #37 | Mar 24 · 10:00 |

### Movido a la Entrega 3 — Versión final

| # | Qué | Responsable | Depende de |
|---|---|---|---|
| #34 | ISS-34 · Grandes refactorizaciones · Separar la interfaz de la lógica en JavaFXApp y las vistas de consola | Luis coordina; cada quien su módulo (sub-issues) | Las 10 pruebas en `develop` |
| Sub-issues de #34 | Uno por módulo: sacar su pantalla de `JavaFXApp` y su vista de consola | Cada quien el módulo de sus pruebas | Las pruebas de ese módulo |
| Sub-issues de #27 | Refactorizaciones de organización de datos en modelos | Katherin | #33 y las pruebas del módulo |
| Sub-issues de #26 | Refactorizaciones de llamadas a métodos en DAO y controladores | José Armando | #33 y las pruebas del módulo |

Junto con las refactorizaciones de **movimiento de funciones, condicionales y generalización**, que ya estaban planeadas para la Entrega 3.

### Carga por persona (Entrega 2)

| Integrante | Issues |
|---|---|
| Luis | #23 detección, #28 pruebas, #36 integración |
| Oswaldo | #22 base de pruebas, #24 detección, #32 pruebas, #37 ejecución y evidencia · revisa todos los PR de pruebas |
| Paola | #25 detección, #31 pruebas, #35 diagrama de clases |
| José Armando | #26 detección, #30 pruebas, #38 documento |
| Katherin | #27 detección, #29 pruebas, #33 matriz · revisa los PR de la matriz |

---

## 2. Dependencias

```mermaid
flowchart LR
    I22["#22 Base de pruebas<br/>Oswaldo"]:::hecho
    I23["#23 Detección GEN/GRA<br/>Luis"]:::hecho
    I24["#24 Detección CON<br/>Oswaldo"]:::hecho
    I25["#25 Detección MOV<br/>Paola"]:::hecho
    I26["#26 Detección LLA<br/>José Armando"]:::hecho
    I27["#27 Detección DAT<br/>Katherin"]:::hecho

    I28["#28 Pruebas venta y consola<br/>Luis"]:::hecho
    I29["#29 Pruebas cliente<br/>Katherin"]:::empieza
    I30["#30 Pruebas producto e inventario<br/>José Armando"]:::hecho
    I31["#31 Pruebas reporte<br/>Paola"]:::hecho
    I32["#32 Pruebas promoción<br/>Oswaldo"]:::empieza
    I33["#33 Matriz integrada<br/>Katherin"]:::empieza
    I35["#35 Diagrama de clases (actual)<br/>Paola"]:::empieza

    I36["#36 develop → main v1.1.0<br/>Luis"]:::final
    I37["#37 Ejecución y evidencia<br/>Oswaldo"]:::final
    I38["#38 Documento de la entrega<br/>José Armando"]:::final

    I22 --> I28 & I29 & I30 & I31 & I32
    I23 & I24 & I25 & I26 & I27 --> I33
    I29 & I32 & I33 & I35 --> I36
    I36 --> I37
    I35 & I37 --> I38

    classDef hecho fill:#8250df,color:#fff,stroke:#6639ba
    classDef empieza fill:#2da44e,color:#fff,stroke:#1a7f37
    classDef final fill:#cf222e,color:#fff,stroke:#a40e26
```

🟪 hecho · 🟩 se puede trabajar ya · 🟥 va al final

### Por qué cada dependencia

| Dependencia | Por qué |
|---|---|
| #22 → pruebas por módulo | `ConexionDB` tiene fija la ruta `data/tienda.db`. Sin la base aislada, las pruebas de DAO escriben en la base real. |
| #23 a #27 → #33 | La matriz integra la detección de las cinco unidades. |
| #29, #32, #33 y #35 → #36 | `main` solo recibe `develop` cuando las 10 pruebas, la matriz y el diagrama están fusionados y en verde. |
| #36 → #37 | La evidencia se toma de un clon limpio de `main`, que es lo que se entrega. |
| #35 y #37 → #38 | El documento lleva el diagrama y el reporte de las pruebas. |
| Pruebas → cualquier refactorización (Entrega 3) | Las pruebas son las que demuestran que el sistema hace lo mismo después del cambio. Refactorizar sin ellas no se puede comprobar. |

### Riesgos

- **`JavaFXApp` y `MainView` los tocan todos en #34 (Entrega 3).** Por eso se reparte por módulo y cada quien saca solo su pantalla. Luis integra al final.
- **Las pruebas no cubren las pantallas.** En la Entrega 3, cada sub-issue de #34 incluye probar a mano su pantalla en JavaFX y en consola.

---

## 3. Calendario

| Cuándo | Qué | Quién |
|---|---|---|
| **Dom 22** | #22 base de pruebas, #23 a #27 detección y pruebas de venta, inventario y reportes | ✅ Hecho |
| **Lun 23 · 23:59** | #29 y #32 pruebas fusionadas (completan las 10) y #33 matriz cerrada | Katherin y Oswaldo |
| **Mar 24 · 07:30** | #35 diagrama de clases del sistema actual fusionado | Paola |
| **Mar 24 · 08:00** | #36 `develop` → `main` y etiqueta `v1.1.0` | Luis |
| **Mar 24 · 09:00** | #37 pruebas ejecutadas y evidencia en `Docs/pruebas/entrega-2/` | Oswaldo |
| **Mar 24 · 10:00** | #38 documento de la entrega, con el párrafo del ajuste al plan | José Armando |

**Entrega 3 (jueves 3 de diciembre):** separación de dominio y presentación (#34) y refactorizaciones de organización de datos y llamadas a métodos; después, movimiento de funciones, condicionales y generalización (30 nov), pruebas de caja negra (1 dic, José Armando coordina), matriz de trazabilidad, Javadoc y diagrama de clases del sistema refactorizado (2 dic), versión final `v2.0.0` (3 dic).

---

## 4. Tablero

| Columna | Significa |
|---|---|
| **Bloqueado** | Tiene una dependencia que todavía no está fusionada en `develop`. No se empieza. |
| **Por hacer** | Ya se puede empezar. |
| **En progreso** | Alguien está trabajando en su rama. |
| **En revisión** | Tiene PR abierto y revisor asignado. |
| **Hecho** | El PR se fusionó y el issue está cerrado. |

---

## 5. Entrega 3 — Versión final

**Qué pide la Entrega 3:** el sistema refactorizado, con las pruebas de caja negra, la matriz de trazabilidad, el Javadoc, la matriz de refactorizaciones cerrada, el diagrama de clases del sistema refactorizado y la versión final `v2.0.0`.

> [!NOTE]
> **Ajuste al plan (30 de noviembre).** De los *code smells* detectados en la Entrega 2, cada integrante aplica **2 refactorizaciones de su unidad**: **10 en total**. Las demás filas de la matriz quedan como *Descartado · Fuera de alcance: 2 refactorizaciones por integrante*.
>
> **Cómo se cuenta.** Una refactorización es **un issue de refactorización**, que junta hallazgos relacionados de la matriz de una misma unidad (normalmente de la misma clase, convenciones §12.1). Se le cuenta al dueño de la unidad, no a quien escribe cada parte del código:
>
> - **La separación (#34) cuenta como 1 refactorización** (GRA-01 y GRA-02, *Separar dominio de la presentación*) y es de **Luis**, dueño de grandes refactorizaciones. Sus 5 sub-issues (#60, #61, #67, #68 y #69) **no son refactorizaciones aparte**: son la misma técnica repartida por módulo, porque todos tocan `JavaFXApp` y `MainView` y hacerla una sola persona era el mayor riesgo de choque.
> - **Las otras 9** son los issues de #71 a #101: 1 de Luis (#87) y 2 de cada uno de los demás.
>
> Por eso la tabla tiene **14 issues de código** (5 sub-issues de la separación + 9 refactorizaciones), pero **10 refactorizaciones**: 2 por integrante.

**Orden del plan de trabajo (propuesta):**

**Separación (#34) → organización de datos y llamadas a métodos → movimiento de funciones, condicionales y generalización → caja negra → trazabilidad, Javadoc, matriz final y diagrama → versión final**

### 5.1 Issues

#### Milestone: Entrega 3 — Versión final

| # | Issue | Responsable | Depende de | Para cuándo |
|---|---|---|---|---|
| #70 | ISS-70 · Docs · Agregar la planeación de la Entrega 3 | Luis | — | Sáb 28 · 14:00 |
| **Separación** | | | | |
| #34 | ISS-34 · Grandes refactorizaciones · Separar la interfaz de la lógica en JavaFXApp y las vistas de consola | Luis coordina | #23, #28 a #32 | Se cierra con sus 5 sub-issues |
| #60 | ISS-60 · Grandes refactorizaciones · Separar la interfaz de la lógica del módulo de ventas (sub-issue de #34) | Luis | — | Dom 29 · 12:00 |
| #61 | ISS-61 · Grandes refactorizaciones · Separar la interfaz de la lógica del módulo de clientes (sub-issue de #34) | Katherin | #29 | Dom 29 · 12:00 |
| #67 | ISS-67 · Grandes refactorizaciones · Separar la interfaz de la lógica del módulo de promociones (sub-issue de #34) | Oswaldo | — | Dom 29 · 12:00 |
| #68 | ISS-68 · Grandes refactorizaciones · Separar la interfaz de la lógica del módulo de reportes (sub-issue de #34) | Paola | — | Dom 29 · 12:00 |
| #69 | ISS-69 · Grandes refactorizaciones · Separar la interfaz de la lógica del módulo de producto e inventario (sub-issue de #34) | José Armando | — | Dom 29 · 12:00 |
| **Organización de datos y llamadas a métodos** | | | | |
| #71 | ISS-71 · Organización de datos · Reemplazar el vencimiento y el código de ProductoModel por objetos (DAT-01) | Katherin | #34 | Mié 2 · 12:00 |
| #73 | ISS-73 · Organización de datos · Reemplazar el tipo y la fecha de MovimientoInventarioModel por objetos (DAT-05, DAT-06) | Katherin | #34 | Mié 2 · 12:00 |
| #76 | ISS-76 · Llamadas a métodos · Parametrizar la búsqueda de BuscarProductoService (LLA-06) | José Armando | #34, #71 | Mié 2 · 12:00 |
| #79 | ISS-79 · Llamadas a métodos · Recibir IMovimientoDAO en el constructor de VentaController (LLA-11) | José Armando | #34 | Mié 2 · 12:00 |
| **Movimiento de funciones, condicionales y generalización** | | | | |
| #87 | ISS-87 · Generalización · Formar método plantilla en PagoEfectivo y PagoTarjeta (GEN-01) | Luis | — | Mié 2 · 12:00 |
| #90 | ISS-90 · Movimiento de funciones · Mover el subtotal, el total y la copia del producto a sus modelos (MOV-01, MOV-02, MOV-09) | Paola | — | Mié 2 · 12:00 |
| #94 | ISS-94 · Movimiento de funciones · Mover la búsqueda de productos al DAO y ocultar el delegado (MOV-08, MOV-10) | Paola | — | Mié 2 · 12:00 |
| #99 | ISS-99 · Condicionales · Cláusulas de guarda al actualizar productos en consola (CON-03) | Oswaldo | #94 | Mié 2 · 12:00 |
| #101 | ISS-101 · Condicionales · Quitar la variable de control de los menús de consola (CON-07) | Oswaldo | — | Mié 2 · 12:00 |
| **Caja negra** | | | | |
| #102 | ISS-102 · Pruebas · Pruebas de caja negra de las dos interfaces | José Armando | #71, #73, #76, #79, #87, #90, #94, #99, #101 | Mié 2 · 18:00 |
| **Trazabilidad, Javadoc, matriz final y diagrama** | | | | |
| #103 | ISS-103 · Docs · Completar y revisar el Javadoc del sistema refactorizado | Paola | #71 a #101 (las 9 refactorizaciones) | Mié 2 · 23:59 |
| #104 | ISS-104 · Diagrama · Hacer el diagrama de clases del sistema refactorizado | Paola | #71 a #101 | Mié 2 · 23:59 |
| #105 | ISS-105 · Matriz · Cerrar la matriz de refactorizaciones | Katherin | #71 a #101 | Mié 2 · 23:59 |
| #106 | ISS-106 · Matriz · Hacer la matriz de trazabilidad | Katherin | #102 | Mié 2 · 23:59 |
| **Versión final** | | | | |
| #107 | ISS-107 · Entrega 3 · Integrar develop en main y publicar v2.0.0 | Luis | #102, #103, #104, #105, #106 | Jue 3 · 08:00 |
| #108 | ISS-108 · Pruebas · Ejecutar las pruebas y reunir la evidencia de la Entrega 3 | Oswaldo | #107 | Jue 3 · 09:00 |
| #109 | ISS-109 · Entrega 3 · Integrar el documento de la entrega | José Armando | #104, #106, #108 | Jue 3 · 10:00 |

> "#71 a #101" significa las 9 refactorizaciones de la tabla: #71, #73, #76, #79, #87, #90, #94, #99 y #101.

**Errores registrados en el milestone (fuera de las refactorizaciones):** #50 (B-10), #51 (B-11), #52 (B-12) y #57 (B-13). Se detectaron al caracterizar el sistema y **no se corrigen** en esta entrega: refactorizar no cambia el comportamiento, y las pruebas de caracterización los documentan tal como están.

### 5.2 Carga por persona (Entrega 3)

| Integrante | Sus 2 refactorizaciones (las que cuentan) | Su módulo en la separación (parte de #34, no suma) | Cierre |
|---|---|---|---|
| Luis | #34 separación (GRA-01, GRA-02) · #87 (GEN-01) | #60 ventas, y coordina e integra #34 | #70 planeación, #107 `v2.0.0` |
| Oswaldo | #99 (CON-03) · #101 (CON-07) | #67 promociones | #108 ejecución y evidencia |
| Paola | #90 (MOV-01, MOV-02, MOV-09) · #94 (MOV-08, MOV-10) | #68 reportes | #103 Javadoc, #104 diagrama |
| José Armando | #76 (LLA-06) · #79 (LLA-11) | #69 producto e inventario | #102 caja negra, #109 documento |
| Katherin | #71 (DAT-01) · #73 (DAT-05, DAT-06) | #61 clientes | #105 matriz final, #106 trazabilidad |

> Algunos issues resuelven varias filas de la matriz (por ejemplo, #90 resuelve MOV-01, MOV-02 y MOV-09). Cuentan como una sola refactorización porque son hallazgos relacionados de la misma unidad que se resuelven juntos, aunque a veces se resuelvan con más de una técnica: #94 usa *Mover método* (MOV-08) y *Ocultar delegado* (MOV-10), y #73 usa *Reemplazar código de tipo con clase* (DAT-05) y *Reemplazar valor de dato con objeto* (DAT-06).

### 5.3 Dependencias

```mermaid
flowchart LR
    I70["#70 Planeación E3<br/>Luis"]:::empieza

    subgraph SEP["Separación · #34"]
        I60["#60 Ventas<br/>Luis"]:::hecho
        I61["#61 Clientes<br/>Katherin"]:::hecho
        I67["#67 Promociones<br/>Oswaldo"]:::hecho
        I68["#68 Reportes<br/>Paola"]:::hecho
        I69["#69 Producto e inventario<br/>José Armando"]:::hecho
    end
    I34["#34 Separar interfaz y lógica<br/>Luis coordina"]:::hecho

    I71["#71 DAT-01<br/>Katherin"]:::hecho
    I73["#73 DAT-05/06<br/>Katherin"]:::hecho
    I76["#76 LLA-06<br/>José Armando"]:::hecho
    I79["#79 LLA-11<br/>José Armando"]:::hecho

    I87["#87 GEN-01<br/>Luis"]:::hecho
    I90["#90 MOV-01/02/09<br/>Paola"]:::hecho
    I94["#94 MOV-08/10<br/>Paola"]:::hecho
    I99["#99 CON-03<br/>Oswaldo"]:::hecho
    I101["#101 CON-07<br/>Oswaldo"]:::hecho

    I102["#102 Caja negra<br/>José Armando"]:::hecho
    I103["#103 Javadoc<br/>Paola"]:::hecho
    I104["#104 Diagrama refactorizado<br/>Paola"]:::hecho
    I105["#105 Matriz final<br/>Katherin"]:::hecho
    I106["#106 Trazabilidad<br/>Katherin"]:::empieza

    I107["#107 develop → main v2.0.0<br/>Luis"]:::final
    I108["#108 Ejecución y evidencia<br/>Oswaldo"]:::final
    I109["#109 Documento de la entrega<br/>José Armando"]:::final

    SEP --> I34
    I34 --> I71 & I73 & I76 & I79
    I71 --> I76
    I94 --> I99
    REF(("9 refactorizaciones")):::nodo
    I71 & I73 & I76 & I79 & I87 & I90 & I94 & I99 & I101 --> REF
    REF --> I102 & I103 & I104 & I105
    I102 --> I106
    I102 & I103 & I104 & I105 & I106 --> I107
    I107 --> I108
    I104 & I106 & I108 --> I109

    classDef hecho fill:#8250df,color:#fff,stroke:#6639ba
    classDef empieza fill:#2da44e,color:#fff,stroke:#1a7f37
    classDef final fill:#cf222e,color:#fff,stroke:#a40e26
    classDef nodo fill:#eaeef2,color:#24292f,stroke:#8c959f
```

🟪 hecho · 🟩 se puede trabajar ya · 🟥 va al final (estado al jueves 3 de diciembre, 12:00)

### 5.4 Por qué cada dependencia

| Dependencia | Por qué |
|---|---|
| Pruebas de la Entrega 2 (#28 a #32) → #34 | La separación mueve código de todas las pantallas. Las 10 pruebas de caracterización comprueban que el sistema hace lo mismo después. |
| #29 → #61 | La separación de clientes necesita primero las pruebas de clientes. |
| #60, #61, #67, #68, #69 → #34 | #34 se cierra cuando los cinco módulos salieron de `JavaFXApp` y de las vistas de consola. Se repartió por módulo porque todos tocan `JavaFXApp` y `MainView`. |
| #34 → #71, #73, #76, #79 | Organización de datos y llamadas a métodos cambian modelos, DAO y firmas que las pantallas usaban directo. Con la separación hecha, el cambio se hace en un solo lugar (el controlador) y no en `JavaFXApp`. |
| #71 → #76 | #71 cambia `codigo` de `ProductoModel` a un objeto, y #76 reescribe la búsqueda de `BuscarProductoService`, que arma los productos con ese campo. Si van al revés, #76 se tiene que ajustar después. |
| #94 → #99 | #94 cambia cómo `MainView.menuInventario()` busca el producto (por el DAO, sin `getBuscador()`), y #99 reordena con cláusulas de guarda ese mismo caso "3". Los dos tocan el mismo método. |
| 9 refactorizaciones → #102 | La caja negra prueba el sistema **ya refactorizado** contra `v1.0-original`. |
| 9 refactorizaciones → #103, #104, #105 | El Javadoc, el diagrama de clases y la matriz cerrada describen el código final. Si se hacen antes, quedan desactualizados. |
| #102 → #106 | La matriz de trazabilidad liga cada requisito con sus pruebas (incluidas las de caja negra) y sus refactorizaciones. |
| #102 a #106 → #107 | `main` solo recibe `develop` cuando el código, las pruebas y la documentación están fusionados y en verde. |
| #107 → #108 | La evidencia se toma de un clon limpio de `main` en `v2.0.0`, que es lo que se entrega. |
| #104, #106 y #108 → #109 | El documento de la entrega lleva el diagrama, la matriz de trazabilidad y el reporte de las pruebas. |

**Movimiento de funciones, condicionales y generalización** (#87, #90, #94, #101) no tienen una dependencia en GitHub con #34 porque trabajan en clases que la separación no movió (`metodoPago`, modelos, DAO y los menús de consola ya separados), pero en el orden del plan van después de la separación y se trabajaron en paralelo con datos y llamadas.

### 5.5 Riesgos

- **`ProductoModel` lo tocan #71 (Katherin) y #90 (Paola).** Cada quien cambia solo sus métodos y trae `develop` antes de abrir el PR.
- **`MainView.menuInventario()` lo tocan #94 y #99.** Por eso #99 espera a #94.
- **#94 usa los métodos públicos de `BuscarProductoService`** que #76 refactoriza. Por eso #76 conserva sus nombres y firmas.
- **Todo el cierre cae el miércoles 2 en la noche.** Si una refactorización se atrasa, se atrasan #102 a #106 y la integración del jueves en la mañana.

### 5.6 Calendario

| Cuándo | Qué | Quién |
|---|---|---|
| **Sáb 28 · 14:00** | #70 planeación de la Entrega 3 | Luis |
| **Dom 29 · 12:00** | #60, #61, #67, #68 y #69: cada módulo separado y probado a mano en JavaFX y consola | Cada quien su módulo |
| **Lun 30** | Ajuste al plan: cada integrante elige 2 *code smells*; se crean #71 a #101 | Todos |
| **Mar 1** | #34 se cierra con sus 5 sub-issues. Empiezan datos y llamadas (#71, #73, #76, #79) | Luis integra |
| **Mar 1 – Mié 2 · 12:00** | Las 9 refactorizaciones fusionadas en `develop` | Todos |
| **Mié 2 · 18:00** | #102 pruebas de caja negra de las dos interfaces | José Armando |
| **Mié 2 · 23:59** | #103 Javadoc, #104 diagrama refactorizado, #105 matriz cerrada y #106 matriz de trazabilidad | Paola y Katherin |
| **Jue 3 · 08:00** | #107 `develop` → `main` y etiqueta `v2.0.0` | Luis |
| **Jue 3 · 09:00** | #108 pruebas ejecutadas y evidencia en `Docs/pruebas/entrega-3/` | Oswaldo |
| **Jue 3 · 10:00** | #109 documento de la entrega | José Armando |
