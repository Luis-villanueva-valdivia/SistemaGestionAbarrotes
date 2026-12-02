package com.tienda.producto;

import java.util.List;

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
}
