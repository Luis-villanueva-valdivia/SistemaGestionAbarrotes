package com.tienda.inventario;

import java.time.LocalDateTime;

/**
 * Movimiento de inventario de un producto: su fecha, su tipo (entrada, salida o
 * ajuste) y la cantidad.
 */
// [DAT-05] Replace Type Code with Class: el tipo de movimiento usa el enum TipoMovimiento
// [DAT-06] Replace Data Value with Object: la fecha del movimiento usa el objeto FechaMovimiento
public class MovimientoInventarioModel {
    private int id;
    private FechaMovimiento fecha;
    private TipoMovimiento tipo;
    private int cantidad;
    private int productoId;

    // Getters
    public int getId() { return id; }

    // [DAT-06] Replace Data Value with Object
    /**
     * Obtiene el objeto de fecha del movimiento de inventario.
     *
     * @return objeto {@link FechaMovimiento} del movimiento
     */
    public FechaMovimiento getFecha() { return fecha; }

    // [DAT-05] Replace Type Code with Class
    /**
     * Obtiene el tipo de movimiento de inventario.
     *
     * @return constante {@link TipoMovimiento} del movimiento
     */
    public TipoMovimiento getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public int getProductoId() { return productoId; }

    // Setters
    public void setId(int id) { this.id = id; }

    // [DAT-06] Replace Data Value with Object
    /**
     * Establece la fecha del movimiento de inventario.
     *
     * @param fecha objeto {@link FechaMovimiento} a asignar
     */
    public void setFecha(FechaMovimiento fecha) { this.fecha = fecha; }

    // [DAT-06] Replace Data Value with Object: sobrecarga para asignar LocalDateTime directamente
    /**
     * Establece la fecha del movimiento a partir de un {@link LocalDateTime}.
     *
     * @param fechaHora fecha y hora a asignar
     */
    public void setFecha(LocalDateTime fechaHora) {
        this.fecha = fechaHora != null ? new FechaMovimiento(fechaHora) : null;
    }

    // [DAT-06] Replace Data Value with Object: sobrecarga de compatibilidad para clientes existentes
    /**
     * Establece la fecha del movimiento a partir de una cadena de texto.
     *
     * @param fecha texto con la fecha del movimiento
     */
    public void setFecha(String fecha) {
        this.fecha = fecha != null ? new FechaMovimiento(fecha) : null;
    }

    // [DAT-05] Replace Type Code with Class
    /**
     * Establece el tipo de movimiento de inventario.
     *
     * @param tipo constante {@link TipoMovimiento} a asignar
     */
    public void setTipo(TipoMovimiento tipo) { this.tipo = tipo; }

    // [DAT-05] Replace Type Code with Class: sobrecarga de compatibilidad para clientes existentes
    /**
     * Establece el tipo de movimiento a partir de una cadena de texto.
     * Si el texto es nulo, vacío o inválido, asigna {@link TipoMovimiento#AJUSTE}.
     *
     * @param tipo texto del tipo de movimiento
     */
    public void setTipo(String tipo){ 
        this.tipo = TipoMovimiento.desdeTexto(tipo);
    }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setProductoId(int productoId) { this.productoId = productoId; }
}