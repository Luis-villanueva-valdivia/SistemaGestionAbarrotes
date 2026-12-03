package com.tienda.metodoPago;

/**
 * Base de los métodos de pago. Define los pasos fijos para procesar un pago
 * y deja a cada tipo de pago su validación y sus mensajes.
 */
// [GEN-01] Form Template Method: procesar fija los pasos y cada pago da su validación y sus mensajes
public abstract class PagoBase implements IMetodoPago {

    /**
     * Procesa el pago: valida el dato del pago; si no es válido imprime el error
     * y regresa {@code false}; si es válido imprime la confirmación y regresa {@code true}.
     *
     * @param monto total a cobrar
     * @return {@code true} si el pago se procesó, {@code false} si no es válido
     */
    @Override
    public final boolean procesar(double monto) {
        if (!esValido(monto)) {
            System.out.println(mensajeError());
            return false;
        }
        imprimirConfirmacion(monto);
        return true;
    }

    /**
     * Revisa si el dato propio del pago permite cobrar el monto.
     *
     * @param monto total a cobrar
     * @return {@code true} si el pago es válido
     */
    protected abstract boolean esValido(double monto);

    /**
     * Mensaje que se imprime cuando el pago no es válido.
     *
     * @return texto del error
     */
    protected abstract String mensajeError();

    /**
     * Imprime en consola la confirmación del pago procesado.
     *
     * @param monto total cobrado
     */
    protected abstract void imprimirConfirmacion(double monto);
}
