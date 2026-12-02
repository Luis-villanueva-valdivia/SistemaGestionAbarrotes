package com.tienda.producto;

public class ProductoModel {
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    private String vencimiento;
    private String descripcion;
    private String categoria;
    private String proveedor;
    private String codigo;

    //Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public String getVencimiento() { return vencimiento; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public String getProveedor() { return proveedor; }
    public String getCodigo() { return codigo; }

    //Setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setVencimiento(String vencimiento) { this.vencimiento = vencimiento; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setProveedor(String proveedor) { this.proveedor = proveedor; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public void actualizarStock() {
        if (this.cantidad > 0) {
            this.cantidad--;
        }
    }

    // [MOV-01] Move Method: el subtotal se calcula en el producto, que es quien tiene el precio y la cantidad
    /**
     * Calcula el subtotal del producto: su precio unitario por la cantidad.
     *
     * @return precio por cantidad
     */
    public double calcularSubtotal() {
        return precio * cantidad;
    }

    // [MOV-09] Move Method: la copia del producto para el carrito la hace el propio producto
    /**
     * Crea una copia de este producto con otra cantidad, para agregarla al
     * carrito sin modificar el producto del inventario.
     *
     * <p>Copia el ID, nombre, precio, código y categoría.</p>
     *
     * @param cantidad cantidad que llevará la copia
     * @return un producto nuevo con los mismos datos y la cantidad indicada
     */
    public ProductoModel copiarConCantidad(int cantidad) {
        ProductoModel copia = new ProductoModel();
        copia.setId(this.id);
        copia.setNombre(this.nombre);
        copia.setPrecio(this.precio);
        copia.setCantidad(cantidad);
        copia.setCodigo(this.codigo);
        copia.setCategoria(this.categoria);
        return copia;
    }
}
