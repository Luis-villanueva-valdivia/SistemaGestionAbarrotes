package com.tienda.venta;

import java.util.List;

import com.tienda.reporte.ReporteModel;

/**
 * Operaciones de acceso a datos de las ventas.
 */
public interface IVentaDAO {
    void registrar(VentaModel v);
    void historial();
    ReporteModel generarReporte(String periodo);
    void historialPorCliente(int clienteId);

    void registrarVenta(VentaModel v);

    // [GRA-02] Separar dominio de la presentación (Separate Domain from Presentation): el historial de la consola se pide por VentaController
    /**
     * Lista todas las ventas registradas.
     *
     * <p>Tiene implementación por defecto para no obligar a los DAO falsos de
     * las pruebas que no la usan; {@link VentaDAO} la implementa.</p>
     *
     * @return las ventas guardadas
     * @throws UnsupportedOperationException si el DAO no lista ventas
     */
    default List<VentaModel> listarTodos() {
        throw new UnsupportedOperationException("Este DAO no lista ventas");
    }
}
