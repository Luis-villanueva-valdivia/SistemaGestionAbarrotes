package com.tienda.venta;

/**
 * Error de una regla de la venta: producto inexistente, cantidad o stock no
 * válidos, carrito vacío o pago incorrecto.
 *
 * <p>El mensaje es el mismo texto que la pantalla le muestra al cajero, así que
 * la vista solo tiene que mostrar {@link #getMessage()}.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): las reglas de la venta avisan con esta excepción en lugar de escribir en la pantalla
public class VentaException extends Exception {

    /**
     * Crea el error con el mensaje que verá el cajero.
     *
     * @param mensaje texto que se muestra en la pantalla de ventas
     */
    public VentaException(String mensaje) {
        super(mensaje);
    }
}
