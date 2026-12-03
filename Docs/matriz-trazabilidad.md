# Matriz de trazabilidad · Entrega 3 (ISS-106)

Relación entre los requisitos funcionales (`RF-01` a `RF-18`) y no funcionales (`RNF-01` a `RNF-06`) de la ERS con las clases, los métodos, las pruebas unitarias (`src/test`) y los casos de prueba de caja negra (`ISS-102`).

## Matriz de trazabilidad

| Requisito | Clase(s) | Método(s) o archivo | Casos de prueba | Estado |
| :--- | :--- | :--- | :--- | :--- |
| **RF-01** | `ProductoModel`, `CodigoProducto`, `Vencimiento`, `ProductoDAO`, `InventarioPane`, `InventarioView` | `ProductoDAO.agregar`, `ProductoDAO.actualizar`, `InventarioPane`, `InventarioView` | `CN-01-G1`, `CN-01-G2`, `CN-01-G3`, `CN-01-G4`, `CN-01-C1`, `CN-01-C2`, `CN-01-C3`, `CN-01-C4` (`B-14`) | Cumplido parcialmente (en consola la edición falla al dejar campos vacíos, registrado en `B-14`) |
| **RF-02** | `MovimientoInventarioModel`, `TipoMovimiento`, `FechaMovimiento`, `MovimientoDAO`, `MovimientoController`, `InventarioPane`, `InventarioView` | `MovimientoDAO.registrar`, `MovimientoController.normalizarTipoMovimiento`, `MovimientoController.registrarMovimiento`, `MovimientoDAOTest` | `CN-02-G1`, `CN-02-G2`, `CN-02-G3`, `CN-02-C1` | Cumplido |
| **RF-03** | `ProductoDAO`, `InventarioPane`, `InventarioView` | `ProductoDAO.eliminar`, `InventarioPane`, `InventarioView` | `CN-03-G1`, `CN-03-C1` | Cumplido |
| **RF-04** | `MovimientoController` | `MovimientoController.verificarStock`, `MovimientoControllerTest` | `CN-04-G/C` (*No aplica en UI*) | No cumplido en interfaz (la lógica existe en `MovimientoController`, pero ninguna pantalla la llama según ERS §3.2) |
| **RF-05** | `MovimientoDAO`, `MovimientoController` | `MovimientoDAO.listarPorProducto`, `MovimientoController.obtenerHistorial` | `CN-05-G/C` (*No aplica en UI*). Sin prueba unitaria | No cumplido en interfaz (los movimientos se registran en BD, pero ninguna pantalla muestra el historial según ERS §3.2). Sin prueba: el método existe, pero ninguna pantalla lo usa |
| **RF-06** | `VentaModel`, `VentaDAO`, `VentaController`, `VentasPane`, `VentasView` | `VentaDAO.registrarVenta`, `VentaController.registrarVenta`, `VentaDAOTest` | `CN-06-G1`, `CN-06-G2`, `CN-06-G4`, `CN-06-G5`, `CN-06-G6`, `CN-06-C1`, `CN-06-C2`, `CN-06-C3` (`B-15`), `CN-06-C4` | Cumplido parcialmente (en consola no permite cancelar venta con efectivo insuficiente, registrado en `B-15`) |
| **RF-07** | `VentaController`, `VentasPane`, `VentasView`, `ClienteDAO` | `VentaController.calcularTotal`, `ClienteDAO.contarVentasMes`, `VentaControllerTest` | `CN-07-G2`, `CN-07-C1` | Cumplido parcialmente (calcula total; promociones no se aplican al vender y descuento del 5 % en gráfica no se persiste en BD según ERS §3.2) |
| **RF-08** | `VentaController`, `VentasPane`, `VentasView` | `VentaController.generarTicket`, `VentasPane`, `VentasView`, `EjemplosBasePruebasTest` | `CN-08-G1`, `CN-08-C1` | Cumplido |
| **RF-09** | `VentaController`, `MovimientoDAO`, `MovimientoInventarioModel` | `VentaController.registrarVenta`, `MovimientoDAO.registrar`, `MovimientoDAOTest` | `CN-09-G1`, `CN-09-C1` | Cumplido |
| **RF-10** | `VentaDAO`, `VentasView` | `VentaDAO.historial`, `VentasView` | `CN-10-G1` (*No aplica en G*), `CN-10-C1` | Cumplido parcialmente (disponible solo en consola; la interfaz gráfica no tiene historial según ERS §3.2) |
| **RF-11** | `BuscarProductoService`, `ProductoDAO`, `InventarioPane`, `InventarioView` | `BuscarProductoService.buscarPorId`, `BuscarProductoService.buscarPorCodigo`, `BuscarProductoService.buscarPorNombre`, `BuscarProductoService.buscarPorCategoria` | `CN-11-G1`, `CN-11-G4`, `CN-11-C1`, `CN-11-C3` | Cumplido parcialmente (gráfica busca por ID/código/categoría; consola busca por código/nombre/categoría y muestra vencimiento según ERS §3.2) |
| **RF-12** | `ClienteModel`, `ClienteDAO`, `ClienteController`, `ClientesPane`, `ClientesView` | `ClienteDAO.registrar`, `ClienteDAO.actualizar`, `ClienteDAO.eliminar`, `ClienteController.registrarCliente`, `ClienteControllerTest`, `ClienteDAOTest` | `CN-12-G1`, `CN-12-G2`, `CN-12-G4`, `CN-12-C1`, `CN-12-C2` | Cumplido parcialmente (en consola solo permite registrar y buscar, no editar ni eliminar según ERS §3.2) |
| **RF-13** | `VentaDAO` | `VentaDAO.historialPorCliente` | `CN-13-G/C` (*No aplica en UI*). Sin prueba unitaria | No cumplido en interfaz (el método existe en `VentaDAO`, pero ninguna pantalla lo invoca según ERS §3.2). Sin prueba: el método existe, pero ninguna pantalla lo usa |
| **RF-14** | `ClienteDAO`, `ClienteController`, `ClientesView`, `VentasPane` | `ClienteDAO.listarFrecuentes`, `ClienteDAO.contarVentasMes`, `ClientesView`, `VentasPane` | `CN-14-G1`, `CN-14-C1` | Cumplido parcialmente (consola lista los 10 con más compras; gráfica aplica 5 % en ticket; no hay asignación manual de beneficios según ERS §3.2) |
| **RF-15** | `PromocionModel`, `PromocionDAO`, `PromocionController`, `PromocionesPane`, `PromocionesView` | `PromocionDAO.agregar`, `PromocionDAO.actualizar`, `PromocionDAO.eliminar`, `PromocionDAOTest`, `PromocionViewTest` | `CN-15-G1`, `CN-15-G3`, `CN-15-G4`, `CN-15-G5`, `CN-15-C1`, `CN-15-C3`, `CN-15-C4` | Cumplido parcialmente (permite CRUD básico, pero no asocia productos/fechas ni valida rango > 100 % registrado en `B-13`) |
| **RF-16** | `ReporteModel`, `ReporteDAO`, `ReporteController`, `ReportesPane`, `ReportesView` | `ReporteDAO.reporteVentas`, `ReporteDAOTest` | `CN-16-G1`, `CN-16-G2`, `CN-16-C1`, `CN-16-C2` | Cumplido |
| **RF-17** | `ReporteModel`, `ReporteDAO`, `ReporteController`, `ReportesPane`, `ReportesView` | `ReporteDAO.reporteInventario`, `ReportesPane`, `ReportesView` | `CN-17-G1`, `CN-17-C1` | Cumplido |
| **RF-18** | `ReporteModel`, `ReporteDAO`, `ReporteController`, `ReportesPane`, `ReportesView` | `ReporteDAO.productoVendidoPorId`, `ReporteDAO.productosPorCategoria`, `ReporteDAOTest` | `CN-18-G1`, `CN-18-G2`, `CN-18-C1`, `CN-18-C2` | Cumplido |
| **RNF-01** | `JavaFXApp`, `ClientesPane`, `InventarioPane`, `VentasPane`, `PromocionesPane`, `ReportesPane`, `app.css` | `JavaFXApp.start`, `app.css` | `CN-01-G1`, `CN-06-G1`, `CN-11-G1`, `CN-12-G1` | Cumplido |
| **RNF-02** | `MainView`, `ClientesView`, `InventarioView`, `VentasView`, `PromocionesView`, `ReportesView`, `InventarioPane`, `VentasPane`, `PromocionesPane` | `MainView.leerOpcion`, `VentasPane`, `PromocionesPane`, `ReporteDAOTest` | `CN-01-G2`, `CN-01-C2`, `CN-06-C2`, `CN-06-C3` (`B-15`) | Cumplido parcialmente (en gráfica al agregar producto con datos no numéricos guarda 0 sin aviso según ERS §3.5, y en consola `B-15`) |
| **RNF-03** | `JavaFXApp`, `ClientesPane`, `InventarioPane`, `VentasPane`, `PromocionesPane`, `ReportesPane`, `ClienteController`, `MovimientoController`, `VentaController`, `PromocionController`, `ReporteController` | Paquetes `com.tienda.*`, Javadoc en clases/métodos públicos, `Docs/matriz-refactorizaciones.md` | Revisión de arquitectura y `mvn javadoc:javadoc` | Cumplido |
| **RNF-04** | `ConexionDB`, `App`, `JavaFXApp` | `ConexionDB.getInstancia`, `data/schema.sql`, `pom.xml` (`mvn javafx:run`) | Ejecución en equipos Windows con Java 17 y Maven | Cumplido |
| **RNF-05** | `ClienteDAO`, `ProductoDAO`, `BuscarProductoService`, `MovimientoDAO`, `VentaDAO`, `PromocionDAO`, `ReporteDAO` | Uso de `PreparedStatement` en todas las consultas SQL | `CN-11-G4` (`' OR '1'='1`) | Cumplido |
| **RNF-06** | `VentaDAO` | `VentaDAO.registrarVenta` (`conn.setAutoCommit(false)` / `commit` / `rollback`) | `VentaDAOTest` (`registrarVenta_guardaVentaYRenglonesRecalculandoElTotal`) | Cumplido |

## Resumen de cobertura y trazabilidad

- **Requisitos incluidos:** 18 funcionales (`RF-01` a `RF-18`) y 6 no funcionales (`RNF-01` a `RNF-06`), siguiendo la plantilla oficial de la entrega (`Requisito | Clase(s) | Método(s) o archivo | Casos de prueba | Estado`).
- **Pruebas unitarias (`src/test`):** Cubren de forma directa 10 requisitos funcionales (`RF-02`, `RF-04`, `RF-06`, `RF-07`, `RF-08`, `RF-09`, `RF-12`, `RF-15`, `RF-16`, `RF-18`) y los no funcionales de fiabilidad e integridad (`RNF-02`, `RNF-06`).
- **Requisitos verificados solo con caja negra (`ISS-102`):** `RF-01`, `RF-03`, `RF-10`, `RF-11`, `RF-14` y `RF-17`.
- **Requisitos sin prueba:** `RF-05` y `RF-13`. El método existe (`MovimientoDAO.listarPorProducto` y `VentaDAO.historialPorCliente`), pero ninguna pantalla lo usa, por eso en caja negra quedan como *No aplica* y no tienen prueba unitaria.
- **Pruebas de caja negra (`ISS-102`):** 58 casos ejecutados (56 `OK` y 2 fallos registrados en `B-14` y `B-15`), más 4 casos marcados como *No aplica* por ausencia de pantalla en la versión original (`v1.0-original`).
- **Refactorizaciones vinculadas (`Docs/matriz-refactorizaciones.md`):** `GRA-01` y `GRA-02` (`#34` - separación de vistas JavaFX), `GEN-01` (`#126`), `CON-03` (`#125`), `CON-07` (`#124`), `MOV-01`, `MOV-02` y `MOV-09` (`#115`), `MOV-08` y `MOV-10` (`#116`), `LLA-06` (`#119`), `LLA-11` (`#121`), `DAT-01` (`#118`), `DAT-05` y `DAT-06` (`#123`).

## Refactorizaciones por requisito

Los RF de cada refactorización se toman de la columna *RF afectados* de `Docs/matriz-refactorizaciones.md`.

| Refactorización | PR | RF que toca |
| :--- | :--- | :--- |
| `GRA-01` | `#110` a `#114` (`#34`) | `RF-01`, `RF-02`, `RF-03`, `RF-06`, `RF-07`, `RF-08`, `RF-09`, `RF-11`, `RF-12`, `RF-14`, `RF-15`, `RF-16`, `RF-17`, `RF-18` |
| `GRA-02` | `#110` a `#114` (`#34`) | `RF-01`, `RF-02`, `RF-03`, `RF-06`, `RF-07`, `RF-08`, `RF-10`, `RF-11`, `RF-12`, `RF-14`, `RF-15` |
| `GEN-01` | `#126` | `RF-06` |
| `CON-03` | `#125` | `RF-01`, `RF-02` |
| `CON-07` | `#124` | `RNF-02` |
| `MOV-01` | `#115` | `RF-06`, `RF-07`, `RF-08` |
| `MOV-02` | `#115` | `RF-06`, `RF-07` |
| `MOV-08` | `#116` | `RF-01`, `RF-06` |
| `MOV-09` | `#115` | `RF-06` |
| `MOV-10` | `#116` | `RF-11` |
| `LLA-06` | `#119` | `RF-11` |
| `LLA-11` | `#121` | `RF-06`, `RF-09` |
| `DAT-01` | `#118` | `RF-01`, `RF-03` |
| `DAT-05` | `#123` | `RF-02`, `RF-05`, `RF-09` |
| `DAT-06` | `#123` | `RF-05` |
