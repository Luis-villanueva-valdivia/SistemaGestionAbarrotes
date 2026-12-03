package com.tienda.producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Consultas de productos por ID, código, nombre o categoría.
 */
public class BuscarProductoService {

    private final Connection conn;

    /**
     * Crea el servicio de búsqueda sobre una conexión abierta.
     *
     * @param conn conexión a la base de datos; si es {@code null}, las búsquedas devuelven una lista vacía
     */
    public BuscarProductoService(Connection conn) {
        this.conn = conn;
    }

    // [LLA-06] Parameterize Method: llama a buscar() y le pasa cómo asignar el parámetro
    /**
     * Busca productos cuyo código sea exactamente el indicado.
     *
     * @param codigo código del producto
     * @return productos encontrados; lista vacía si no hay o si falla la consulta
     */
    public List<ProductoModel> buscarPorCodigo(String codigo) {
        String sql = "SELECT id, nombre, precio, cantidad, vencimiento, descripcion, categoria, proveedor, codigo FROM producto WHERE codigo = ?";
        return buscar(sql, ps -> ps.setString(1, codigo), "Error en búsqueda de productos: ");
    }

    // [LLA-06] Parameterize Method: llama a buscar() y le pasa cómo asignar el parámetro
    /**
     * Busca productos cuyo nombre contenga el texto indicado.
     *
     * @param nombre texto a buscar dentro del nombre
     * @return productos encontrados; lista vacía si no hay o si falla la consulta
     */
    public List<ProductoModel> buscarPorNombre(String nombre) {
        String sql = "SELECT id, nombre, precio, cantidad, vencimiento, descripcion, categoria, proveedor, codigo FROM producto WHERE nombre LIKE ?";
        return buscar(sql, ps -> ps.setString(1, "%" + nombre + "%"), "Error en búsqueda de productos: ");
    }

    // [LLA-06] Parameterize Method: llama a buscar() y le pasa cómo asignar el parámetro
    /**
     * Busca productos cuya categoría contenga el texto indicado.
     *
     * @param categoria texto a buscar dentro de la categoría
     * @return productos encontrados; lista vacía si no hay o si falla la consulta
     */
    public List<ProductoModel> buscarPorCategoria(String categoria) {
        String sql = "SELECT id, nombre, precio, cantidad, vencimiento, descripcion, categoria, proveedor, codigo FROM producto WHERE categoria LIKE ?";
        return buscar(sql, ps -> ps.setString(1, "%" + categoria + "%"), "Error en búsqueda de productos: ");
    }

    // [LLA-06] Parameterize Method: ya no copia el cuerpo de buscar(); solo cambia setInt por setString
    /**
     * Busca un producto por su ID.
     *
     * @param id ID del producto
     * @return lista con el producto encontrado; lista vacía si no existe o si falla la consulta
     */
    public List<ProductoModel> buscarPorId(int id) {
        String sql = "SELECT id, nombre, precio, cantidad, vencimiento, descripcion, categoria, proveedor, codigo FROM producto WHERE id = ?";
        return buscar(sql, ps -> ps.setInt(1, id), "Error en búsqueda de producto por id: ");
    }

    // [LLA-06] Parameterize Method: recibe lo que cambia entre búsquedas (asignación del parámetro y mensaje de error)
    private List<ProductoModel> buscar(String sql, AsignadorParametro asignador, String mensajeError) {
        List<ProductoModel> lista = new ArrayList<>();
        if (conn == null) {
            System.out.println("No hay conexión a la base de datos. Búsqueda de productos vacía.");
            return lista;
        }
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            asignador.asignar(ps);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ProductoModel p = new ProductoModel();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setPrecio(rs.getDouble("precio"));
                    p.setCantidad(rs.getInt("cantidad"));
                    p.setVencimiento(rs.getString("vencimiento"));
                    p.setDescripcion(rs.getString("descripcion"));
                    p.setCategoria(rs.getString("categoria"));
                    p.setProveedor(rs.getString("proveedor"));
                    p.setCodigo(rs.getString("codigo"));
                    lista.add(p);
                }
            }
        } catch (SQLException e) {
            System.out.println(mensajeError + e.getMessage());
        }
        return lista;
    }

    @FunctionalInterface
    private interface AsignadorParametro {
        void asignar(PreparedStatement ps) throws SQLException;
    }
}
