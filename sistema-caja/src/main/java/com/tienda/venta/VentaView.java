package com.tienda.venta;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.tienda.cliente.ClienteModel;
import com.tienda.metodoPago.PagoEfectivo;
import com.tienda.metodoPago.PagoTarjeta;
import com.tienda.producto.ProductoModel;

/**
 * Vista de consola del módulo de ventas: pide los datos de una venta y muestra
 * el ticket y el historial.
 *
 * <p>Las reglas las resuelve {@link VentaController}.</p>
 */
public class VentaView {

    // [MOV-01] Move Method: el subtotal de cada renglón se pide a ProductoModel
    /**
     * Muestra en consola una venta completa como ticket: ID, fecha, cliente,
     * cada producto con su cantidad, precio y subtotal, y el total guardado.
     *
     * @param v venta a mostrar; si es {@code null} se imprime "Venta no encontrada."
     */
    public void mostrarVenta(VentaModel v) {
        if (v == null) {
            System.out.println("Venta no encontrada.");
            return;
        }
        System.out.println("===== TICKET =====");
        System.out.println("ID: " + v.getId());
        System.out.println("Fecha: " + v.getFecha());
        System.out.println("Cliente: " + v.getCliente());
        System.out.println("Productos:");
        for (ProductoModel p : v.getProductos()) {
            System.out.printf(" - %s x%d  @ $%.2f  = $%.2f%n",
                    p.getNombre(), p.getCantidad(), p.getPrecio(), p.calcularSubtotal());
        }
        System.out.printf("Total: $%.2f%n", v.getTotal());
        System.out.println("==================");
    }

    // [GRA-02] Separar dominio de la presentación (Separate Domain from Presentation): la vista ya no crea ProductoDAO ni ClienteDAO; busca y suma con VentaController
    // [MOV-09] Move Method: la copia del producto para la venta se pide a ProductoModel.copiarConCantidad()
    /**
     * Pide en consola los datos de una venta: el teléfono del cliente, los
     * productos con su cantidad y el método de pago.
     *
     * @param scanner         entrada de la consola
     * @param ventaController controlador que busca el cliente y los productos y
     *                        calcula el total; creado con el constructor completo
     * @return la venta lista para registrarse, o {@code null} si se cancela o no
     *         tiene productos
     */
    public VentaModel pedirDatosVenta(Scanner scanner, VentaController ventaController) {
        VentaModel v = new VentaModel();
        List<ProductoModel> seleccion = new ArrayList<>();

        // Pedir teléfono para verificar cliente registrado, o vacío para venta sin cliente
        System.out.print("Teléfono cliente (vacío para venta sin cliente): ");
        String telefono = scanner.nextLine().trim();
        if (telefono.isEmpty()) {
            v.setCliente(""); // venta sin cliente registrado
        } else {
            ClienteModel c = ventaController.buscarClientePorTelefono(telefono);
            if (c != null) {
                v.setCliente(c.getNombre());
                System.out.println("Cliente verificado: " + c.getNombre());
            } else {
                System.out.println("No existe un cliente registrado con ese teléfono.");
                System.out.print("Continuar sin cliente? (s/n): ");
                String r = scanner.nextLine().trim().toLowerCase();
                if (!r.equals("s")) return null;
                v.setCliente("");
            }
        }

        while (true) {
            System.out.print("ID producto (vacío para terminar): ");
            String s = scanner.nextLine().trim();
            if (s.isEmpty()) break;
            int id;
            try { id = Integer.parseInt(s); } catch (NumberFormatException e) {
                System.out.println("ID inválido."); continue;
            }
            ProductoModel encontrado = ventaController.buscarProducto(id);
            if (encontrado == null) {
                System.out.println("Producto no encontrado para ID=" + id);
                continue;
            }
            System.out.print("Cantidad: ");
            int qty;
            try { qty = Integer.parseInt(scanner.nextLine().trim()); } catch (NumberFormatException e) {
                System.out.println("Cantidad inválida."); continue;
            }
            ProductoModel copia = encontrado.copiarConCantidad(qty);
            seleccion.add(copia);
        }

        v.setProductos(seleccion.toArray(new ProductoModel[0]));
        v.setFecha(new Date());
        double total = ventaController.calcularSubtotal(seleccion);
        v.setTotal(total);

        if (seleccion.isEmpty()) {
            System.out.println("No se puede registrar una venta sin productos.");
            return null;
        }

        // Selección de método de pago
        while (true) {
            System.out.println("Seleccione método de pago: 1) Efectivo 2) Tarjeta");
            System.out.print("Opción: ");
            String optPago = scanner.nextLine().trim();
            if (optPago.equals("1")) {
                v.setMetodoPago("Efectivo");
                PagoEfectivo pago = new PagoEfectivo();
                while (true) {
                    System.out.print("Monto recibido: ");
                    try {
                        double montoRecibido = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                        pago.setMontoRecibido(montoRecibido);
                        if (!pago.procesar(total)) {
                            System.out.println("Intentar nuevamente con un monto suficiente.");
                            continue;
                        }
                        v.setMontoPagado(montoRecibido);
                        v.setCambio(pago.calcularCambio(total));
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Monto inválido.");
                    }
                }
                break;
            } else if (optPago.equals("2")) {
                v.setMetodoPago("Tarjeta");
                PagoTarjeta pago = new PagoTarjeta();
                while (true) {
                    System.out.print("Número de tarjeta: ");
                    String numero = scanner.nextLine().trim();
                    pago.setNumTarjeta(numero);
                    if (!pago.procesar(total)) {
                        System.out.println("Número de tarjeta inválido. Intente de nuevo.");
                        continue;
                    }
                    v.setNumeroTarjeta(numero);
                    v.setMontoPagado(total);
                    v.setCambio(0.0);
                    break;
                }
                break;
            } else {
                System.out.println("Método de pago inválido. Seleccione 1 o 2.");
            }
        }

        return v;
    }

    // Muestra una lista de ventas (resumen)
    public void mostrarHistorial(List<VentaModel> ventas) {
        if (ventas == null || ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }
        System.out.println("===== HISTORIAL DE VENTAS =====");
        for (VentaModel v : ventas) {
            System.out.printf("ID:%d  Fecha:%s  Cliente:%s  Total:$%.2f%n",
                    v.getId(), v.getFecha(), v.getCliente(), v.getTotal());
        }
        System.out.println("===============================");
    }
}
