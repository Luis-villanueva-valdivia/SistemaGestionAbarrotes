package com.tienda.metodoPago;

/**
 * Pago con tarjeta: es válido si tiene número de tarjeta.
 */
// [GEN-01] Form Template Method: solo da su validación y sus mensajes; los pasos están en PagoBase
public class PagoTarjeta extends PagoBase {
    private String numTarjeta;

    public String getNumTarjeta() { return numTarjeta; }
    public void setNumTarjeta(String numTarjeta) { this.numTarjeta = numTarjeta; }

    /** {@inheritDoc} Es válido si el número de tarjeta no está vacío. */
    @Override
    protected boolean esValido(double monto) {
        return numTarjeta != null && !numTarjeta.isEmpty();
    }

    /** {@inheritDoc} */
    @Override
    protected String mensajeError() {
        return "Número de tarjeta inválido";
    }

    /** {@inheritDoc} */
    @Override
    protected void imprimirConfirmacion(double monto) {
        System.out.println("Pago con tarjeta procesado: $" + monto);
    }
}
