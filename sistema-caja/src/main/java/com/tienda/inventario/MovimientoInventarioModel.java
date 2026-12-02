package com.tienda.inventario;

// [DAT-05] Replace Type Code with Class: el tipo de movimiento usa el enum TipoMovimiento
public class MovimientoInventarioModel {
    private int id;
    private String fecha;
    private TipoMovimiento tipo;
    private int cantidad;
    private int productoId;

    // Getters
    public int getId() { return id; }
    public String getFecha() { return fecha; }

    // [DAT-05] Replace Type Code with Class
    /**
     * Obtiene el tipo de movimiento de inventario
     *
     * @return constante {@link TipoMovimiento} del movimiento
     */
    public TipoMovimiento getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }
    public int getProductoId() { return productoId; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    // [DAT-05] Replace Type Code with Class
    /**
     * Establece el tipo de movimiento de inventario
     *
     * @param tipo constante {@link TipoMovimiento} a asignar
     */
    public void setTipo(TipoMovimiento tipo) { this.tipo = tipo; }

    // [DAT-05] Replace Type Code with Class: sobrecarga de compatibilidad para clientes existentes
    /**
     * Establece el tipo de movimiento a partir de una cadena de texto
     *
     * @param tipo texto del tipo de movimiento
     */
    public void setTipo(String tipo){ 
        this.tipo = TipoMovimiento.desdeTexto(tipo);
    }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setProductoId(int productoId) { this.productoId = productoId; }
}