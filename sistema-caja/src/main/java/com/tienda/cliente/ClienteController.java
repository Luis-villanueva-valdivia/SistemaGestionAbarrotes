package com.tienda.cliente;

import java.util.List;

/**
 * Controlador del módulo de clientes: registra, busca, actualiza y elimina
 * clientes a través de {@link IClienteDAO}.
 *
 * <p>Lo usan la pestaña de clientes de JavaFX, la consola y {@code VentaController}
 * para el cliente por teléfono; ninguno usa el DAO directamente.</p>
 */
public class ClienteController {

    private final IClienteDAO clienteDAO;

    public ClienteController(IClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public void registrarCliente(ClienteModel c) {
        clienteDAO.registrar(c);
    }

    public void actualizarCliente(ClienteModel c) {
        clienteDAO.actualizar(c);
    }

    public ClienteModel buscarCliente(int id) {
        return clienteDAO.buscar(id);
    }

    public List<ClienteModel> listarClientesFrecuentes() {
        return clienteDAO.listarFrecuentes();
    }

    public List<ClienteModel> listarTodos() {
        return clienteDAO.listarTodos();
    }

    public void eliminarCliente(int id) {
        clienteDAO.eliminar(id);
    }

    public ClienteModel buscarPorTelefono(String telefono) {
        return clienteDAO.buscarPorTelefono(telefono);
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): el alta del cliente por teléfono sale de la pantalla de ventas
    /**
     * Busca el cliente con ese teléfono y, si no existe, lo registra con el
     * nombre {@code "Cliente <teléfono>"}.
     *
     * @param telefono teléfono del cliente; no debe estar vacío
     * @return el cliente encontrado o el recién creado, ya con su ID
     */
    public ClienteModel buscarOCrearPorTelefono(String telefono) {
        ClienteModel cliente = clienteDAO.buscarPorTelefono(telefono);
        if (cliente == null) {
            cliente = new ClienteModel();
            cliente.setNombre("Cliente " + telefono);
            cliente.setTelefono(telefono);
            clienteDAO.registrar(cliente);
            cliente = clienteDAO.buscarPorTelefono(telefono); // Obtener id
        }
        return cliente;
    }

    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la pantalla de ventas ya no consulta el DAO para el descuento
    /**
     * Cuenta las compras del cliente en el mes actual.
     *
     * @param clienteId ID del cliente
     * @return número de ventas del mes; 0 si no tiene
     */
    public int contarVentasMes(int clienteId) {
        return clienteDAO.contarVentasMes(clienteId);
    }
}