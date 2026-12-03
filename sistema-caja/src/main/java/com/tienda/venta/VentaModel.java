package com.tienda.venta;

import java.util.Date;

import com.tienda.producto.ProductoModel;

/**
 * Venta: fecha, cliente, productos, total, descuento y datos del pago.
 *
 * <p>Calcula su total a partir de sus productos con {@link #calcularTotal()}.</p>
 */
public class VentaModel {
    private int id;
    private Date fecha;
    private double total;
    private ProductoModel[] productos;
    private String cliente; // nombre del cliente
    private Integer clienteId; // id del cliente
    private double descuento;

    private String metodoPago;
    private String numeroTarjeta;
    private double montoPagado;
    private double cambio;

    // Getters
    public int getId() { return id; }
    public Date getFecha() { return fecha; }
    public double getTotal() { return total; }
    public ProductoModel[] getProductos() { return productos != null ? productos : new ProductoModel[0]; }
    public String getCliente() { return cliente; }
    public Integer getClienteId() { return clienteId; }
    public double getDescuento() { return descuento; }
    public String getMetodoPago() { return metodoPago; }
    public String getNumeroTarjeta() { return numeroTarjeta; }
    public double getMontoPagado() { return montoPagado; }
    public double getCambio() { return cambio; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
    public void setTotal(double total) { this.total = total; }
    public void setProductos(ProductoModel[] productos) { this.productos = productos; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
    public void setNumeroTarjeta(String numeroTarjeta) { this.numeroTarjeta = numeroTarjeta; }
    public void setMontoPagado(double montoPagado) { this.montoPagado = montoPagado; }
    public void setCambio(double cambio) { this.cambio = cambio; }

    // [MOV-02] Move Method: el total se calcula en la venta, que es quien tiene los productos
    /**
     * Calcula el total de la venta sumando el subtotal de cada producto.
     *
     * <p>No usa el total guardado ni el descuento: solo precio por cantidad.</p>
     *
     * @return suma de los subtotales; 0 si la venta no tiene productos
     */
    public double calcularTotal() {
        double total = 0;
        for (ProductoModel p : getProductos()) {
            total += p.calcularSubtotal();
        }
        return total;
    }
}