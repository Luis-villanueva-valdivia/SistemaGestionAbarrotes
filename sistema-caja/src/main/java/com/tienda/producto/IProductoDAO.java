package com.tienda.producto;

import java.util.List;

/**
 * Operaciones de acceso a datos de los productos.
 *
 * <p>Las búsquedas por ID, código, nombre y categoría tienen implementación por
 * defecto que delega en {@link BuscarProductoService}; quien llama no necesita
 * {@link #getBuscador()}.</p>
 */
public interface IProductoDAO {
    void agregar(ProductoModel p);
    void actualizar(ProductoModel p);
    void eliminar(int id);
    List<ProductoModel> listarTodos();
    BuscarProductoService getBuscador();

    // [MOV-08] Move Method: la búsqueda por ID va al DAO; ya no se traen todos los productos para filtrarlos
    /**
     * Busca un producto por su ID directamente en la base de datos.
     *
     * @param id ID del producto
     * @return lista con el producto encontrado; lista vacía si no existe
     */
    default List<ProductoModel> buscarPorId(int id) {
        return getBuscador().buscarPorId(id);
    }

    // [MOV-10] Hide Delegate: el DAO recibe la búsqueda y la delega en BuscarProductoService; quien llama ya no usa getBuscador()
    /**
     * Busca productos por código exacto. Delega en {@link BuscarProductoService#buscarPorCodigo(String)}.
     *
     * @param codigo código del producto
     * @return productos encontrados; lista vacía si no hay
     */
    default List<ProductoModel> buscarPorCodigo(String codigo) {
        return getBuscador().buscarPorCodigo(codigo);
    }

    // [MOV-10] Hide Delegate: el DAO recibe la búsqueda y la delega en BuscarProductoService; quien llama ya no usa getBuscador()
    /**
     * Busca productos cuyo nombre contenga el texto. Delega en {@link BuscarProductoService#buscarPorNombre(String)}.
     *
     * @param nombre texto parcial del nombre
     * @return productos encontrados; lista vacía si no hay
     */
    default List<ProductoModel> buscarPorNombre(String nombre) {
        return getBuscador().buscarPorNombre(nombre);
    }

    // [MOV-10] Hide Delegate: el DAO recibe la búsqueda y la delega en BuscarProductoService; quien llama ya no usa getBuscador()
    /**
     * Busca productos cuya categoría contenga el texto. Delega en {@link BuscarProductoService#buscarPorCategoria(String)}.
     *
     * @param categoria texto parcial de la categoría
     * @return productos encontrados; lista vacía si no hay
     */
    default List<ProductoModel> buscarPorCategoria(String categoria) {
        return getBuscador().buscarPorCategoria(categoria);
    }
}
