package com.tienda.inventario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tienda.util.ConexionDB;

/**
 * Acceso a la base de datos de los movimientos de inventario (tabla {@code movimiento}).
 *
 * <p>Al registrar un movimiento también ajusta el stock del producto.</p>
 */
public class MovimientoDAO implements IMovimientoDAO {

    private final Connection conn;

    public MovimientoDAO() {
        conn = ConexionDB.getInstancia().getConexion();
    }

    /**
     * Guarda el movimiento y ajusta el stock del producto: una salida lo resta, una
     * entrada lo suma y un ajuste suma la cantidad tal cual. El stock nunca queda
     * debajo de 0.
     *
     * <p>Si no hay conexión a la base de datos, solo imprime un aviso.</p>
     *
     * @param m movimiento a registrar; no debe ser {@code null}
     */
    @Override
    public void registrar(MovimientoInventarioModel m) {
        if (conn == null) {
            System.out.println("No hay conexión a la base de datos. No se puede registrar movimiento.");
            return;
        }
        String sql = "INSERT INTO movimiento (fecha, tipo, cantidad, producto_id) VALUES (?,?,?,?)";

        // [DAT-05] Replace Type Code with Class: persiste y evalúa el tipo usando TipoMovimiento
        // [DAT-06] Replace Data Value with Object: persiste la fecha desde FechaMovimiento
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, m.getFecha() != null ? m.getFecha().getValor() : null);
            ps.setString(2, m.getTipo() != null ? m.getTipo().name() : null);
            ps.setInt(3, m.getCantidad());
            ps.setInt(4, m.getProductoId());
            ps.executeUpdate();
            // Ajustar stock del producto según el tipo de movimiento
            int delta;
            if (TipoMovimiento.SALIDA == m.getTipo()) {
                delta = -Math.abs(m.getCantidad());
            } else if (TipoMovimiento.ENTRADA == m.getTipo()) {
                delta = Math.abs(m.getCantidad());
            } else {
                // AJUSTE u otros: usar la cantidad tal cual (permite negativo)
                delta = m.getCantidad();
            }

            // Obtener stock actual
            String sel = "SELECT cantidad FROM producto WHERE id = ?";
            try (PreparedStatement ps2 = conn.prepareStatement(sel)) {
                ps2.setInt(1, m.getProductoId());
                try (ResultSet rs = ps2.executeQuery()) {
                    if (rs.next()) {
                        int actual = rs.getInt("cantidad");
                        int nuevo = actual + delta;
                        if (nuevo < 0) nuevo = 0;
                        String upd = "UPDATE producto SET cantidad = ? WHERE id = ?";
                        try (PreparedStatement ps3 = conn.prepareStatement(upd)) {
                            ps3.setInt(1, nuevo);
                            ps3.setInt(2, m.getProductoId());
                            ps3.executeUpdate();
                        }
                    }
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al registrar movimiento: " + e.getMessage());
        }
    }

    @Override
    public List<MovimientoInventarioModel> listarPorProducto(int idProducto) {
        String sql = "SELECT id, fecha, tipo, cantidad, producto_id FROM movimiento WHERE producto_id = ? ORDER BY fecha DESC";
        List<MovimientoInventarioModel> lista = new ArrayList<>();
        if (conn == null) {
            System.out.println("No hay conexión a la base de datos. Lista de movimientos vacía.");
            return lista;
        }
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProducto);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    MovimientoInventarioModel m = new MovimientoInventarioModel();
                    m.setId(rs.getInt("id"));
                    m.setFecha(rs.getString("fecha"));
                    m.setTipo(rs.getString("tipo"));
                    m.setCantidad(rs.getInt("cantidad"));
                    m.setProductoId(rs.getInt("producto_id"));
                    lista.add(m);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al listar movimientos: " + e.getMessage());
        }
        return lista;
    }
}