package com.tienda.venta;

import java.util.List;

import com.tienda.inventario.TipoMovimiento;
import com.tienda.cliente.ClienteController;
import com.tienda.cliente.ClienteModel;
import com.tienda.inventario.IMovimientoDAO;
import com.tienda.inventario.MovimientoInventarioModel;
import com.tienda.producto.IProductoDAO;
import com.tienda.producto.ProductoModel;

/**
 * Reglas de la venta: armar el carrito, calcular subtotales y descuentos,
 * validar el pago, registrar la venta y armar el ticket.
 *
 * <p>Lo usan la pestaña de ventas de JavaFX ({@code ui.VentasPane}) y la vista
 * de consola ({@link VentaView}); ninguna de las dos usa los DAO directamente.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): recibe la lógica de ventas que estaba en JavaFXApp y en VentaView
public class VentaController {

    private IVentaDAO ventaDAO;
    private final IProductoDAO productoDAO;
    private final ClienteController clienteController;
    private final IMovimientoDAO movimientoDAO;

    /**
     * Crea el controlador solo con el DAO de ventas.
     *
     * <p>Sirve para calcular totales y armar tickets. Los métodos que buscan
     * productos o clientes, y {@link #registrarVenta(VentaModel)}, necesitan el
     * constructor completo.</p>
     *
     * @param ventaDAO DAO de ventas
     */
    public VentaController(IVentaDAO ventaDAO) {
        this(ventaDAO, null, null, null);
    }

    // [LLA-11] Agregar parámetro (Add Parameter): recibe IMovimientoDAO en lugar de crear MovimientoDAO en registrarVenta
    /**
     * Crea el controlador con todo lo que usan las pantallas de ventas.
     *
     * @param ventaDAO          DAO de ventas
     * @param productoDAO       DAO de productos, para buscar el producto y su stock
     * @param clienteController controlador de clientes, para el cliente por teléfono
     * @param movimientoDAO     DAO de movimientos, para registrar la salida de inventario de cada venta
     */
    public VentaController(IVentaDAO ventaDAO, IProductoDAO productoDAO, ClienteController clienteController,
            IMovimientoDAO movimientoDAO) {
        this.ventaDAO = ventaDAO;
        this.productoDAO = productoDAO;
        this.clienteController = clienteController;
        this.movimientoDAO = movimientoDAO;
    }

    // [LLA-11] Agregar parámetro (Add Parameter): usa el IMovimientoDAO recibido en el constructor
    /**
     * Guarda la venta y registra un movimiento de tipo SALIDA por cada producto
     * vendido, para ajustar el inventario.
     *
     * @param v venta a registrar; no debe ser {@code null}
     */
    public void registrarVenta(VentaModel v) {
        ventaDAO.registrarVenta(v);
        // Por cada producto vendido, registrar un movimiento de tipo SALIDA para ajustar inventario
        for (ProductoModel p : v.getProductos()) {
            MovimientoInventarioModel m = new MovimientoInventarioModel();
            m.setProductoId(p.getId());
            m.setTipo(TipoMovimiento.SALIDA);
            m.setCantidad(p.getCantidad());
            m.setFecha(java.time.LocalDateTime.now().toString());
            movimientoDAO.registrar(m);
        }
    }

    // [MOV-02] Move Method: delega el total a VentaModel.calcularTotal()
    /**
     * Calcula el total de una venta sumando el subtotal de cada producto.
     * Delega en {@link VentaModel#calcularTotal()}.
     *
     * @param v venta con sus productos; no debe ser {@code null}
     * @return total de la venta, sin descuentos
     */
    public double calcularTotal(VentaModel v) {
        return v.calcularTotal();
    }

    // Aplicar descuento
    public double aplicarDescuento(double total, double descuento) {
        return total - (total * descuento / 100);
    }

    // [MOV-01] Move Method: el subtotal de cada renglón se pide a ProductoModel
    /**
     * Imprime en consola el ticket de una venta: el cliente, cada producto con
     * su cantidad y subtotal, el total y los datos del método de pago (monto
     * recibido y cambio si es efectivo, o la tarjeta si es tarjeta).
     *
     * @param v venta a imprimir; no debe ser {@code null}
     */
    public void generarTicket(VentaModel v) {

        System.out.println("===== TICKET =====");
        System.out.println("Cliente: " + v.getCliente());

        for (ProductoModel p : v.getProductos()) {
            System.out.println(
                    p.getNombre() +
                            " x" + p.getCantidad() +
                            " = $" + String.format("%.2f", p.calcularSubtotal())
            );
        }

        System.out.println("Total: $" + String.format("%.2f", calcularTotal(v)));
        if (v.getMetodoPago() != null) {
            System.out.println("Método de pago: " + v.getMetodoPago());
            if (v.getMetodoPago().equalsIgnoreCase("Efectivo")) {
                System.out.println("Monto recibido: $" + String.format("%.2f", v.getMontoPagado()));
                System.out.println("Cambio: $" + String.format("%.2f", v.getCambio()));
            } else if (v.getMetodoPago().equalsIgnoreCase("Tarjeta")) {
                System.out.println("Tarjeta: " + v.getNumeroTarjeta());
            }
        }
        System.out.println("==================");
    }

    // [GRA-02] Separar dominio de la presentación (Separate Domain from Presentation): la consola ya no crea su propio ProductoDAO para buscar
    // [MOV-08] Move Method: la búsqueda por ID se pide a IProductoDAO.buscarPorId()
    /**
     * Busca un producto del inventario por su ID.
     *
     * @param productoId ID del producto
     * @return el producto, o {@code null} si no existe
     */
    public ProductoModel buscarProducto(int productoId) {
        List<ProductoModel> encontrados = productoDAO.buscarPorId(productoId);
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la validación del carrito sale de JavaFXApp
    // [MOV-09] Move Method: la copia del artículo se pide a ProductoModel.copiarConCantidad()
    /**
     * Revisa que el producto exista, que la cantidad sea mayor que cero y que
     * alcance el stock, y arma el artículo que se agrega al carrito.
     *
     * <p>No cambia el inventario: el stock se descuenta al registrar la venta.</p>
     *
     * @param productoId ID del producto
     * @param cantidad   cantidad que se quiere vender
     * @return una copia del producto con la cantidad pedida
     * @throws VentaException si el producto no existe, la cantidad no es mayor
     *                        que cero o no hay stock suficiente
     */
    public ProductoModel prepararArticulo(int productoId, int cantidad) throws VentaException {
        ProductoModel producto = buscarProducto(productoId);
        if (producto == null) {
            throw new VentaException("Producto no encontrado.");
        }
        if (cantidad <= 0) {
            throw new VentaException("Cantidad debe ser mayor que cero.");
        }
        if (cantidad > producto.getCantidad()) {
            throw new VentaException("Stock insuficiente. Disponible: " + producto.getCantidad());
        }
        return producto.copiarConCantidad(cantidad);
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): el subtotal ya no se calcula en la tabla del carrito
    // [MOV-01] Move Method: delega el subtotal a ProductoModel.calcularSubtotal()
    /**
     * Calcula el subtotal de un artículo: precio por cantidad.
     * Delega en {@link ProductoModel#calcularSubtotal()}.
     *
     * @param item artículo del carrito
     * @return precio unitario por cantidad
     */
    public double calcularSubtotal(ProductoModel item) {
        return item.calcularSubtotal();
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): el subtotal del carrito ya no se calcula en las vistas
    /**
     * Suma el subtotal de todos los artículos.
     *
     * @param items artículos del carrito o de la venta
     * @return suma de precio por cantidad, sin descuentos; 0 si no hay artículos
     */
    public double calcularSubtotal(List<ProductoModel> items) {
        return items.stream().mapToDouble(this::calcularSubtotal).sum();
    }

    // [GRA-02] Separar dominio de la presentación (Separate Domain from Presentation): la consola ya no crea su propio ClienteDAO
    /**
     * Busca el cliente registrado con ese teléfono, sin crear uno nuevo.
     *
     * @param telefono teléfono del cliente
     * @return el cliente, o {@code null} si no hay ninguno con ese teléfono
     */
    public ClienteModel buscarClientePorTelefono(String telefono) {
        return clienteController.buscarPorTelefono(telefono);
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): el descuento de cliente frecuente sale de JavaFXApp
    /**
     * Calcula el descuento de cliente frecuente: 5 % del subtotal si el cliente
     * ya tiene al menos una compra en el mes.
     *
     * @param cliente  cliente de la venta, o {@code null} si es cliente ocasional
     * @param subtotal subtotal de la venta
     * @return el descuento en pesos; 0 si no aplica
     */
    public double calcularDescuento(ClienteModel cliente, double subtotal) {
        if (cliente == null) {
            return 0.0;
        }
        int ventasMes = clienteController.contarVentasMes(cliente.getId());
        if (ventasMes >= 1) {
            return subtotal * 0.05;
        }
        return 0.0;
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): las reglas de "Registrar venta" salen de JavaFXApp
    /**
     * Arma la venta de la pantalla gráfica a partir del carrito: busca o crea el
     * cliente por teléfono, calcula el descuento y el total, y valida el pago.
     *
     * <p>Si se escribe un teléfono que no existe, el cliente se crea aunque
     * después falle el pago, igual que antes. La venta todavía no se guarda: para
     * eso está {@link #registrarVenta(VentaModel)}.</p>
     *
     * @param carrito    artículos del carrito
     * @param telefono   teléfono del cliente; vacío para cliente ocasional
     * @param metodoPago {@code "Efectivo"} o {@code "Tarjeta"}
     * @param datoPago   monto recibido (efectivo) o número de tarjeta
     * @return la venta lista para registrarse
     * @throws VentaException si el carrito está vacío o el pago no es válido
     */
    public VentaModel prepararVenta(List<ProductoModel> carrito, String telefono, String metodoPago, String datoPago)
            throws VentaException {
        if (carrito.isEmpty()) {
            throw new VentaException("Agregue productos al carrito antes de completar la venta.");
        }
        double subtotal = calcularSubtotal(carrito);

        ClienteModel cliente = null;
        if (!telefono.isEmpty()) {
            cliente = clienteController.buscarOCrearPorTelefono(telefono);
        }

        double descuento = calcularDescuento(cliente, subtotal);
        double total = subtotal - descuento;

        VentaModel venta = new VentaModel();
        venta.setProductos(carrito.toArray(new ProductoModel[0]));
        venta.setCliente(cliente != null ? cliente.getNombre() : "Cliente ocasional");
        venta.setClienteId(cliente != null ? cliente.getId() : null);
        venta.setTotal(total);
        venta.setMetodoPago(metodoPago);
        venta.setDescuento(descuento);

        if (metodoPago.equals("Efectivo")) {
            double montoRecibido;
            try {
                montoRecibido = Double.parseDouble(datoPago.replace(',', '.'));
            } catch (NumberFormatException e) {
                throw new VentaException("Ingrese un monto válido para efectivo.");
            }
            if (montoRecibido < total) {
                throw new VentaException("El monto recibido es insuficiente.");
            }
            venta.setMontoPagado(montoRecibido);
            venta.setCambio(montoRecibido - total);
        } else {
            if (datoPago.isEmpty()) {
                throw new VentaException("Ingrese el número de tarjeta.");
            }
            venta.setNumeroTarjeta(datoPago);
            venta.setMontoPagado(total);
            venta.setCambio(0.0);
        }
        return venta;
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): el ticket ya no se arma en JavaFXApp (antes buildTicket)
    /**
     * Arma el texto del ticket que muestra la pantalla gráfica.
     *
     * <p>El subtotal sale de los artículos; el total, el pago y el descuento, de
     * la venta.</p>
     *
     * @param items artículos vendidos
     * @param venta venta ya registrada
     * @return el ticket en varias líneas
     */
    public String generarTextoTicket(List<ProductoModel> items, VentaModel venta) {
        StringBuilder builder = new StringBuilder();
        builder.append("===== TICKET =====\n");
        builder.append("Cliente: ").append(venta.getCliente()).append("\n");
        double subtotal = calcularSubtotal(items);
        items.forEach(p -> builder.append(p.getNombre())
                .append(" x")
                .append(p.getCantidad())
                .append(" = $")
                .append(String.format("%.2f", calcularSubtotal(p)))
                .append("\n"));
        builder.append("Subtotal: $").append(String.format("%.2f", subtotal)).append("\n");
        if (venta.getDescuento() > 0) {
            builder.append("Descuento cliente frecuente: -$").append(String.format("%.2f", venta.getDescuento())).append("\n");
        }
        builder.append("Total: $").append(String.format("%.2f", venta.getTotal())).append("\n");
        builder.append("Método de pago: ").append(venta.getMetodoPago()).append("\n");
        if (venta.getMetodoPago().equals("Efectivo")) {
            builder.append("Monto recibido: $").append(String.format("%.2f", venta.getMontoPagado())).append("\n");
            builder.append("Cambio: $").append(String.format("%.2f", venta.getCambio())).append("\n");
        } else {
            builder.append("Tarjeta: ").append(venta.getNumeroTarjeta()).append("\n");
        }
        builder.append("==================");
        return builder.toString();
    }

    // [GRA-02] Separar dominio de la presentación (Separate Domain from Presentation): MainView ya no llama a ventaDAO.listarTodos()
    /**
     * Lista todas las ventas registradas, para el historial de la consola.
     *
     * @return las ventas guardadas
     */
    public List<VentaModel> listarVentas() {
        return ventaDAO.listarTodos();
    }
}
