package com.tienda.inventario;

import java.time.LocalDateTime;
import java.util.List;

import com.tienda.producto.IProductoDAO;
import com.tienda.producto.ProductoModel;

/**
 * Controlador del módulo de producto e inventario.
 *
 * <p>Concentra las reglas y el acceso a datos para que las vistas (JavaFX y
 * consola) solo pidan y muestren datos.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): recibe la lógica de inventario que estaba en JavaFXApp y MainView
public class MovimientoController {

    private final IProductoDAO productoDAO;
    private final IMovimientoDAO movimientoDAO;

    public MovimientoController(IProductoDAO productoDAO, IMovimientoDAO movimientoDAO) {
        this.productoDAO = productoDAO;
        this.movimientoDAO = movimientoDAO;
    }

    // ===================== CRUD PRODUCTOS =====================

    public void agregarProducto(ProductoModel p) {
        productoDAO.agregar(p);
    }

    public void actualizarProducto(ProductoModel p) {
        productoDAO.actualizar(p);
    }

    public void eliminarProducto(int id) {
        productoDAO.eliminar(id);
    }

    public List<ProductoModel> listarProductos() {
        return productoDAO.listarTodos();
    }

    /**
     * Busca un producto por su ID; se lo pide al DAO con {@link IProductoDAO#buscarPorId(int)}.
     *
     * @param id ID del producto
     * @return el producto, o {@code null} si no existe
     */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): sale de las vistas la búsqueda con listarTodos().stream().filter
    // [MOV-08] Move Method: la búsqueda por ID se pide a IProductoDAO.buscarPorId()
    public ProductoModel buscarProductoPorId(int id) {
        List<ProductoModel> encontrados = productoDAO.buscarPorId(id);
        return encontrados.isEmpty() ? null : encontrados.get(0);
    }

    // ===================== STOCK =====================

    public List<ProductoModel> verificarStock(int umbral) {
        return productoDAO.listarTodos().stream()
                .filter(p -> p.getCantidad() <= umbral)
                .toList();
    }

    // ===================== MOVIMIENTOS =====================

   /**
     * Normaliza el tipo de movimiento que captura la interfaz gráfica: AJUSTE se
     * trata como ENTRADA y solo se aceptan ENTRADA o SALIDA.
     *
     * @param tipo texto capturado por el usuario; no debe ser {@code null}
     * @return {@link TipoMovimiento#ENTRADA} o {@link TipoMovimiento#SALIDA}, o {@code null} si el tipo no es válido
     */
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): sale de JavaFXApp la normalización y validación
    // [DAT-05] Replace Type Code with Class: normaliza y devuelve TipoMovimiento en lugar de texto
    public TipoMovimiento normalizarTipoMovimiento(String tipo) {
        if (tipo == null) {
            return null;
        }
        try {
            TipoMovimiento parsed = TipoMovimiento.valueOf(tipo.trim().toUpperCase());
            if (parsed == TipoMovimiento.AJUSTE) {
                return TipoMovimiento.ENTRADA;
            }
            if (parsed == TipoMovimiento.ENTRADA || parsed == TipoMovimiento.SALIDA) {
                return parsed;
            }
            return null;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Arma un movimiento con la fecha y hora actuales y lo registra.
     *
     * @param productoId ID del producto
     * @param tipo       tipo ya normalizado ({@link TipoMovimiento#ENTRADA} o {@link TipoMovimiento#SALIDA})
     * @param cantidad   cantidad del movimiento
     */
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): sale de JavaFXApp la creación del movimiento y de MovimientoDAO
    // [DAT-05] Replace Type Code with Class: recibe TipoMovimiento en lugar de texto
    public void registrarMovimiento(int productoId, TipoMovimiento tipo, int cantidad) {
        MovimientoInventarioModel m = new MovimientoInventarioModel();
        m.setProductoId(productoId);
        m.setTipo(tipo);
        m.setCantidad(cantidad);
        m.setFecha(LocalDateTime.now().toString());
        movimientoDAO.registrar(m);
    }

    /**
     * Sobrecarga de compatibilidad para registrar un movimiento recibiendo el tipo en texto.
     *
     * @param productoId ID del producto
     * @param tipo       tipo en texto ("ENTRADA" o "SALIDA")
     * @param cantidad   cantidad del movimiento
     */
    // [DAT-05] Replace Type Code with Class: sobrecarga de compatibilidad
    public void registrarMovimiento(int productoId, String tipo, int cantidad) {
        registrarMovimiento(productoId, normalizarTipoMovimiento(tipo), cantidad);
    }

    /**
     * Registra directamente un modelo de movimiento de inventario.
     *
     * @param m modelo de movimiento a registrar
     */
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation)
    public void registrarMovimiento(MovimientoInventarioModel m) {
        movimientoDAO.registrar(m);
    }

    public List<MovimientoInventarioModel> verHistorialMovimientos(int idProducto) {
        return movimientoDAO.listarPorProducto(idProducto);
    }

    // ===================== BÚSQUEDA =====================

    // [MOV-08] Move Method: la búsqueda por ID se pide a IProductoDAO.buscarPorId()
    /**
     * Busca productos por ID.
     *
     * @param id ID del producto
     * @return productos encontrados; lista vacía si no hay
     */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): las vistas ya no usan BuscarProductoService directamente
    public List<ProductoModel> buscarPorId(int id) {
        return productoDAO.buscarPorId(id);
    }

    // [MOV-10] Hide Delegate: la búsqueda se pide al DAO, que la delega en el buscador
    /**
     * Busca productos por código exacto.
     *
     * @param codigo código del producto
     * @return productos encontrados; lista vacía si no hay
     */
    public List<ProductoModel> buscarPorCodigo(String codigo) {
        return productoDAO.buscarPorCodigo(codigo);
    }

    // [MOV-10] Hide Delegate: la búsqueda se pide al DAO, que la delega en el buscador
    /**
     * Busca productos cuyo nombre contenga el texto.
     *
     * @param nombre texto parcial del nombre
     * @return productos encontrados; lista vacía si no hay
     */
    public List<ProductoModel> buscarPorNombre(String nombre) {
        return productoDAO.buscarPorNombre(nombre);
    }

    // [MOV-10] Hide Delegate: la búsqueda se pide al DAO, que la delega en el buscador
    /**
     * Busca productos cuya categoría contenga el texto.
     *
     * @param categoria texto parcial de la categoría
     * @return productos encontrados; lista vacía si no hay
     */
    public List<ProductoModel> buscarPorCategoria(String categoria) {
        return productoDAO.buscarPorCategoria(categoria);
    }
}