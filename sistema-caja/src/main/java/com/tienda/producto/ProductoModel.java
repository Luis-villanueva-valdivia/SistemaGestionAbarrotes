package com.tienda.producto;

/**
 * Producto del inventario: nombre, precio, cantidad en stock, vencimiento, código,
 * descripción, categoría y proveedor.
 *
 * <p>También calcula su subtotal y crea la copia que se agrega al carrito.</p>
 */
// [DAT-01] Replace Data Value with Object: vencimiento y código ahora usan objetos dedicados
public class ProductoModel {
    private int id;
    private String nombre;
    private double precio;
    private int cantidad;
    private Vencimiento vencimiento;
    private String descripcion;
    private String categoria;
    private String proveedor;
    private CodigoProducto codigo;

    //Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }

    // [DAT-01] Replace Data Value with Object
    /**
     * Obtiene el objeto de vencimiento del producto.
     * 
     * @return objeto {@link Vencimiento} del producto
     */
    public Vencimiento getVencimiento() { return vencimiento; }

    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public String getProveedor() { return proveedor; }

    // [DAT-01] Replace Data Value with Object
    /**
     * Obtiene el objeto de código del producto.
     * 
     * @return objeto {@link CodigoProducto} del producto
     */
    public CodigoProducto getCodigo() { return codigo; }

    //Setters
    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

   // [DAT-01] Replace Data Value with Object
    /**
     * Establece la fecha de vencimiento del producto.
     *
     * @param vencimiento objeto {@link Vencimiento} a asignar
     */
    public void setVencimiento(Vencimiento vencimiento) { this.vencimiento = vencimiento; }

    // [DAT-01] Replace Data Value with Object: sobrecarga de compatibilidad
    /**
     * Establece la fecha de vencimiento del producto a partir de una cadena de texto.
     *
     * @param vencimiento cadena con la fecha de vencimiento
     */
    public void setVencimiento(String vencimiento) {
        this.vencimiento = vencimiento != null ? new Vencimiento(vencimiento) : null;
    }

    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setProveedor(String proveedor) { this.proveedor = proveedor; }

    // [DAT-01] Replace Data Value with Object
    /**
     * Establece el código del producto.
     *
     * @param codigo objeto {@link CodigoProducto} a asignar
     */
    public void setCodigo(CodigoProducto codigo) { this.codigo = codigo; }

    // [DAT-01] Replace Data Value with Object: sobrecarga de compatibilidad
    /**
     * Establece el código del producto a partir de una cadena de texto.
     *
     * @param codigo cadena con el código del producto
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo != null ? new CodigoProducto(codigo) : null;
    }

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
