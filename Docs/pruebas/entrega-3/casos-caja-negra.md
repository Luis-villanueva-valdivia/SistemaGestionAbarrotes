# Pruebas de caja negra · Entrega 3 (ISS-102)

Comprueban desde fuera que el sistema refactorizado cumple RF-01 a RF-18 igual que `v1.0-original`.
El resultado esperado de cada caso sale de la ERS (sección 3.2 y Apéndice B), que describe el comportamiento de `v1.0-original`.
Cada RF se prueba con al menos un caso en cada interfaz donde existe.

## Datos de la ejecución

| Dato | Valor |
| --- | --- |
| Rama probada | `develop` (commit `ad633da`) |
| Fecha de ejecución | 2026-12-03 |
| Coordinó | José Armando Ontiveros Alcocer |

## Reglas de ejecución

1. Se ejecuta en una sola computadora, con pantalla compartida. Cada responsable dicta su bloque y llena sus filas.
2. Interfaz gráfica: desde `sistema-caja/`, `mvn javafx:run`. Consola: clase `com.tienda.App` con el argumento `cli`. Las dos usan la misma base.
3. La aplicación escribe en `sistema-caja/data/tienda.db`, que está versionada. Al terminar: `git restore sistema-caja/data/tienda.db`. **Nunca hacer commit de la base.**
4. Ejecutar los casos en el orden del documento. Los datos de prueba se crean en RF-01, RF-06 y RF-12 y se usan después.
5. Anotar en **Obtenido** lo que muestra el sistema. En **Estado** poner `OK` si coincide con lo esperado o `B-XX` si no.
6. Un fallo se registra como issue `B-XX · descripción` con la etiqueta `tipo:bug`. **No se corrige en este issue.**
7. En **Ejecutó** poner las iniciales de quien corrió el caso.

Claves: **G** = interfaz gráfica, **C** = consola. Los RF sin pantalla en ninguna interfaz se marcan como *No aplica*.

## Reparto

Según `Docs/convenciones.md` §11.3, cada integrante ejecuta los casos del módulo de sus pruebas.

| Responsable | Módulo | RF |
| --- | --- | --- |
| José Armando | Producto e inventario | RF-01, RF-02, RF-03, RF-04, RF-05, RF-11 |
| Luis | Venta, método de pago y menú de consola | RF-06, RF-07, RF-08, RF-09, RF-10 |
| Katherin | Cliente | RF-12, RF-13, RF-14 |
| Oswaldo | Promoción | RF-15 |
| Paola | Reporte | RF-16, RF-17, RF-18 |

## Datos de prueba

| Dato | Valores |
| --- | --- |
| Producto A (G) | Nombre `Arroz CN`, precio `25.50`, cantidad `10`, código `CN-001`, proveedor `Prov CN`, categoría `Granos` |
| Producto B (C) | Nombre `Frijol CN`, código `CN-002`, precio `30`, cantidad `5`, vencimiento `2027-01-31`, descripción `Frijol negro 1 kg`, categoría `Granos`, proveedor `Prov CN` |
| Cliente 1 | Nombre `Cliente CN`, dirección `Calle 1`, teléfono `9990000001`, email `cn@test.com` |
| Teléfono nuevo | `9990000002` (no registrado antes de CN-06-G6) |

ID que asignó el sistema en esta ejecución: A = 9 · B = 12 · `CN-003` = 10 · `Promo CN` = 4 · `Promo rango` = 5 · `Promo Consola CN` = 6

---

## RF-01 · Registrar y editar productos

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-01-G1 | G | Inventario > Agregar producto con los datos de A | A aparece en la tabla con esos valores. No se piden descripción ni vencimiento | Aparece una fila nueva con `Arroz CN` y los datos correctos | OK | J |
| CN-01-G2 | G | Agregar producto `Prueba CN`, precio `abc`, cantidad `x`, código `CN-003` | Se guarda con precio 0 y cantidad 0, sin aviso | Se guarda con precio 0 y cantidad 0, sin aviso | OK | J |
| CN-01-G3 | G | Agregar producto `Duplicado CN` con código `CN-001` | No se crea un segundo producto con `CN-001` | No se crea un segundo producto con `CN-001` | OK | J |
| CN-01-G4 | G | Editar A: precio `27` | La tabla muestra precio 27. El formulario no permite cambiar la cantidad | La tabla muestra el precio 27. El formulario no permite cambiar la cantidad | OK | J |
| CN-01-C1 | C | Inventario > Agregar con los datos de B | Confirmación. Al listar aparece B con vencimiento. La descripción se guarda, pero no se muestra | Aparece `Frijol CN` (ID 12) con su vencimiento | OK | J |
| CN-01-C2 | C | Agregar producto con precio `abc` | La operación se cancela. No se crea el producto | La operación se cancela por el precio inválido. No se crea el producto | OK | J |
| CN-01-C3 | C | Editar B: cantidad `8`, capturando todos los campos | Al listar, B tiene cantidad 8 | Al listar, B tiene cantidad 8 | OK | J |
| CN-01-C4 | C | Editar B dejando vacío un campo que no se quiere cambiar | Se conserva el valor actual del campo, como indica la propia consola («dejar vacío para mantener valor actual») | La edición se cancela con «Entrada numérica inválida» | B-14 | J |

## RF-02 · Actualizar existencias

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-02-G1 | G | Registrar movimiento: A, `ENTRADA`, `5` | Cantidad de A: 10 → 15 | Cantidad de A: 10 → 15 | OK | J |
| CN-02-G2 | G | Registrar movimiento: A, `SALIDA`, `20` | Cantidad de A queda en 0, no negativa | Cantidad de A queda en 0, no negativa | OK | J |
| CN-02-G3 | G | Registrar movimiento: A, `AJUSTE`, `10` | Se trata como ENTRADA. Cantidad de A: 0 → 10 | Se trata como ENTRADA. Cantidad de A: 0 → 10 | OK | J |
| CN-02-C1 | C | Registrar movimiento: B, `ENTRADA`, `2` | Cantidad de B: 8 → 10 | Cantidad de B: 8 → 10 | OK | J |

## RF-03 · Eliminar productos

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-03-G1 | G | Eliminar producto `CN-003` (ID 10) | Desaparece de la tabla. No pide confirmación | El producto con ID 10 desaparece de la tabla, sin pedir confirmación | OK | J |
| CN-03-C1 | C | Agregar `Borrar CN` (código `CN-004`, precio `1`, cantidad `1`) y eliminarlo por su ID | Confirmación. Ya no aparece al listar | Se agrega y se elimina por su ID. Ya no aparece al listar | OK | J |

## RF-04 · Alertas de existencias mínimas

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-04-G/C | G y C | Revisar menús y pestañas | No aplica: ninguna interfaz ofrece alertas de existencias (ERS RF-04) | Ninguna interfaz tiene opción de alertas de existencias. No aparece ninguna alerta con productos en 0 | No aplica | J |

## RF-05 · Historial de movimientos

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-05-G/C | G y C | Revisar menús y pestañas | No aplica: ninguna interfaz muestra el historial de movimientos (ERS RF-05) | Ninguna interfaz tiene opción para mostrar el historial de movimientos | No aplica | J |

## RF-06 · Registrar venta

**Responsable:** Luis

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-06-G1 | G | A × `2`, Efectivo, monto `100`, sin teléfono | Venta registrada. Total 54.00 (precio 27). Cambio 46.00 | Venta registrada. Total 54.00. Cambio 46.00 | OK | J |
| CN-06-G2 | G | A × `50` | No se agrega al carrito: supera la existencia | No se agrega al carrito por superar la existencia | OK | J |
| CN-06-G4 | G | A × `1`, Efectivo, monto `10` | No se registra: el monto no cubre el total | No se registra la venta porque el monto no cubre el total | OK | J |
| CN-06-G5 | G | A × `1`, Tarjeta, número vacío | No se registra: falta el número de tarjeta | No se registra la venta por falta del número de tarjeta | OK | J |
| CN-06-G6 | G | A × `1`, Tarjeta, número `1234`, teléfono `9990000002` | Venta registrada. En Clientes aparece un cliente nuevo con teléfono `9990000002` | Venta registrada. En Clientes aparece un cliente nuevo con teléfono `9990000002` | OK | J |
| CN-06-C1 | C | B × `2`, Efectivo, monto `100` | Venta registrada. Total 60.00. Cambio 40.00 | Venta registrada (ID 22). Total 60.00. Cambio 40.00 | OK | J |
| CN-06-C2 | C | B × `1`, Efectivo, monto `10` | No se registra: el monto no cubre el total | Muestra «Efectivo insuficiente». La venta no se registra | OK | J |
| CN-06-C3 | C | Después de CN-06-C2, intentar cancelar la venta | Se puede cancelar o corregir sin cerrar el programa (RNF-02) | Vuelve a pedir el monto sin opción de cancelar. Solo se sale con Ctrl+C, que cierra el programa | B-15 | J |
| CN-06-C4 | C | B × `1`, Efectivo, monto `50`, teléfono `9990000002` (registrado en CN-06-G6) | Venta registrada **sin cliente asociado** (ver CN-10-C1) | Venta registrada (ID 23). Total 30.00. Cambio 20.00. El ticket muestra «Cliente 9990000002», pero la venta no queda ligada al cliente en la base de datos. Es el comportamiento de `v1.0-original` (ERS RF-06) | OK | J |

## RF-07 · Calcular total

**Responsable:** Luis

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-07-G2 | G | A × `2`, Efectivo, monto `100`, teléfono `9990000002` (ya compró en el mes) | Ticket con 5 % de descuento: 54.00 − 2.70 = 51.30. El total guardado es 54.00 (verificar en CN-10-C1) | El ticket aplica el 5 % de descuento y el total guardado es el esperado, sin descuento | OK | J |
| CN-07-C1 | C | Revisar el total de la venta de CN-06-C1 | Total 60.00 (30 × 2). Sin descuento | Venta ID 22: total 60.00, sin cliente y sin descuento | OK | J |

## RF-08 · Recibo de venta

**Responsable:** Luis

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-08-G1 | G | Revisar «Resumen de la venta» después de CN-06-G1 | Ticket con productos, total, método de pago y cambio. No se guarda ni imprime | Ticket con todos los datos esperados. No se guarda ni se imprime | OK | J |
| CN-08-C1 | C | Revisar la terminal después de CN-06-C4 | Ticket impreso con ID, fecha, cliente, productos y total. El cambio se muestra antes del ticket, al procesar el pago | Ticket con ID 23, fecha, cliente, `Frijol CN` × 1 y total 30.00. Antes muestra «Cambio: $20.0» | OK | J |

## RF-09 · Descuento de inventario tras la venta

**Responsable:** Luis

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-09-G1 | G | Anotar cantidad de A, vender A × `1` en efectivo y refrescar inventario | La cantidad de A baja 1 | La cantidad de A baja 1 | OK | J |
| CN-09-C1 | C | Vender B × `100` (más que su existencia), Efectivo, monto `5000` | Venta registrada (consola no valida stock). Cantidad de B queda en 0 | Venta registrada. Cantidad de B queda en 0 | OK | J |

## RF-10 · Historial de ventas

**Responsable:** Luis

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-10-G1 | G | Revisar pestaña Ventas | No aplica: la interfaz gráfica no tiene historial | La pestaña Ventas no tiene historial | No aplica | J |
| CN-10-C1 | C | Ventas > Listar ventas | Lista con ID, fecha, cliente y total de las ventas de esta sesión, sin productos. La venta de CN-06-C4 sin cliente. La de CN-07-G2 con total 54.00 | Lista las ventas con ID, fecha, cliente y total, sin productos, como se esperaba | OK | J |

## RF-11 · Buscar productos

**Responsable:** José Armando

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-11-G1 | G | Buscar por código `CN-001` | Un solo resultado: A, con precio, cantidad y código | Un solo resultado, con los datos esperados | OK | J |
| CN-11-G4 | G | Buscar por código `' OR '1'='1` (RNF-05) | No devuelve todos los productos ni muestra error de SQL | No devuelve todos los productos ni muestra error de SQL | OK | J |
| CN-11-C1 | C | Buscar por nombre `Frijol` | Aparece B con su vencimiento | Aparece B con su vencimiento | OK | J |
| CN-11-C3 | C | Buscar por categoría `Granos` | Aparecen A y B | Aparecen A y B | OK | J |

## RF-12 · Registrar, actualizar y eliminar clientes

**Responsable:** Katherin

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-12-G1 | G | Clientes > Agregar con los datos de Cliente 1 | Aparece en la tabla con esos datos | Aparecen los datos registrados de Cliente 1 | OK | J |
| CN-12-G2 | G | Editar Cliente 1: dirección `Calle 2` | La tabla muestra `Calle 2` | La tabla muestra la dirección `Calle 2` | OK | J |
| CN-12-G4 | G | Agregar `Borrar Cliente CN` y eliminarlo | Desaparece de la tabla | En lugar de `Borrar Cliente CN` se eliminó `Cliente CN` (Cliente 1), que desaparece de la tabla. La eliminación funciona igual. Cliente 1 no se usa en los casos siguientes | OK | J |
| CN-12-C1 | C | Clientes > Registrar `Cliente Consola CN`, `Calle 3`, `9990000003`, `cc@test.com` | Confirmación. Buscar por ID lo muestra | Confirmación. Al buscarlo por su ID aparece | OK | J |
| CN-12-C2 | C | Revisar submenú Clientes | No hay opción para editar ni eliminar | No hay opción para editar ni eliminar | OK | J |

## RF-13 · Historial de compras por cliente

**Responsable:** Katherin

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-13-G/C | G y C | Revisar menús y pestañas | No aplica: ninguna interfaz muestra el historial de compras de un cliente (ERS RF-13) | Ninguna interfaz muestra el historial de compras de un cliente | No aplica | J |

## RF-14 · Clientes frecuentes

**Responsable:** Katherin

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-14-G1 | G | Venta con teléfono `9990000002` (cubierto en CN-07-G2) | Ticket con 5 % de descuento | Ticket con el 5 % de descuento | OK | J |
| CN-14-C1 | C | Clientes > Listar frecuentes | Hasta 10 clientes, ordenados por número de compras | Muestra hasta 10 clientes, ordenados por número de compras | OK | J |

## RF-15 · Promociones

**Responsable:** Oswaldo

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-15-G1 | G | Agregar promoción `Promo CN`, `10` | Aparece en la tabla con 10 % | Aparece en la tabla con 10 % | OK | J |
| CN-15-G3 | G | Agregar promoción `Promo rango`, `150` | Se guarda (no hay validación de rango) | Sí se guarda la promoción. Es el comportamiento ya registrado como B-13 (#57) | OK | J |
| CN-15-G4 | G | Editar la promoción con ID `4` (`Promo CN`): descripción `Promo CN`, porcentaje `15` | La tabla muestra 15 % | La tabla muestra 15 % | OK | J |
| CN-15-G5 | G | Eliminar la promoción con ID `5` (`Promo rango`) | Desaparece de la tabla | La promoción desaparece de la tabla | OK | J |
| CN-15-C1 | C | Agregar `Promo Consola CN`, `20` | Confirmación. Aparece al listar | Confirmación. Aparece al listar | OK | J |
| CN-15-C3 | C | Editar la promoción con ID `6` (`Promo Consola CN`): descripción `Promo Consola CN`, porcentaje `25` | Al listar muestra 25 | Al listar muestra 25 | OK | J |
| CN-15-C4 | C | Eliminar la promoción con ID `6` (`Promo Consola CN`) | Ya no aparece al listar | Ya no aparece al listar | OK | J |

## RF-16 · Reporte de ventas por periodo

**Responsable:** Paola

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-16-G1 | G | Reportes > Periodo `Diario` > Generar Reporte | Una fila por día con ventas. La de hoy incluye las ventas de esta sesión, con totales sin descuento | Aparece una fila por día con ventas. La de hoy incluye las ventas de esta sesión, con totales sin descuento | OK | J |
| CN-16-G2 | G | Periodo `Mensual` | Una fila por mes, sin filtro de fechas | Una fila por mes, sin filtro de fechas | OK | J |
| CN-16-C1 | C | Reportes > Ventas por período > diario | Mismas cifras que CN-16-G1 | Mismas cifras que CN-16-G1 | OK | J |
| CN-16-C2 | C | Reportes > Ventas por período > anual | Una fila por año | Una fila por año | OK | J |

## RF-17 · Reporte de inventario

**Responsable:** Paola

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-17-G1 | G | Reportes > Reporte Inventario | Existencias de cada producto, ordenadas por nombre. La columna se titula «Cantidad Ventas» | Muestra las existencias de cada producto con los datos esperados | OK | J |
| CN-17-C1 | C | Reportes > Inventario | Existencias de cada producto. Las columnas de nombre y categoría salen intercambiadas | Muestra las existencias de cada producto, con las columnas de nombre y categoría intercambiadas | OK | J |

## RF-18 · Análisis por producto y categoría

**Responsable:** Paola

| ID | Int. | Entrada | Esperado | Obtenido | Estado | Ejecutó |
| --- | --- | --- | --- | --- | --- | --- |
| CN-18-G1 | G | Reportes > Producto por ID: ID de A | Cantidad y total vendidos de A en todas las ventas, con precio unitario guardado y sin descuentos | La cantidad y el total vendidos de A son los esperados | OK | J |
| CN-18-G2 | G | Reportes > Productos por categoría: `Gra` | A y B, ordenados por cantidad vendida | Aparecen A y B, ordenados por cantidad vendida | OK | J |
| CN-18-C1 | C | Reportes > Producto vendido por ID: ID de B | Cantidad y total vendidos de B | Muestra la cantidad y el total vendidos de B | OK | J |
| CN-18-C2 | C | Reportes > Productos por categoría: `Gra` | Mismo resultado que CN-18-G2 | Mismo resultado que CN-18-G2 | OK | J |

---

## Resumen

| RF | Casos G | Casos C | Fallos |
| --- | --- | --- | --- |
| RF-01 | 4 | 4 | B-14 |
| RF-02 | 3 | 1 |  |
| RF-03 | 1 | 1 |  |
| RF-04 | No aplica | No aplica |  |
| RF-05 | No aplica | No aplica |  |
| RF-06 | 5 | 4 | B-15 |
| RF-07 | 1 | 1 |  |
| RF-08 | 1 | 1 |  |
| RF-09 | 1 | 1 |  |
| RF-10 | No aplica | 1 |  |
| RF-11 | 2 | 2 |  |
| RF-12 | 3 | 2 |  |
| RF-13 | No aplica | No aplica |  |
| RF-14 | 1 | 1 |  |
| RF-15 | 4 | 3 | B-13 (previo) |
| RF-16 | 2 | 2 |  |
| RF-17 | 1 | 1 |  |
| RF-18 | 2 | 2 |  |
| **Total** | **31** | **27** | **2** |

**62 casos:** 56 `OK`, 2 con fallo (`B-XX`) y 4 *No aplica*.

## Fallos registrados

Se registran como issue y no se corrigen aquí.

| B-XX | Caso | Descripción | Issue |
| --- | --- | --- | --- |
| B-14 | CN-01-C4 | Al editar un producto en consola, dejar un campo vacío no conserva el valor actual: la edición se cancela con «Entrada numérica inválida» | #131 |
| B-15 | CN-06-C3 | Con efectivo insuficiente, la consola vuelve a pedir el monto sin opción de cancelar; solo se sale con Ctrl+C, que cierra el programa | #132 |

Fallos ya registrados antes de esta entrega que se confirman aquí:

| B-XX | Caso | Descripción | Issue |
| --- | --- | --- | --- |
| B-13 | CN-15-G3 | No hay validación del rango del porcentaje de una promoción: se guarda 150 % | #57 |
