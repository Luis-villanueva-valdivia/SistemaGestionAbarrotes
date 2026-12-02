package com.tienda.metodoPago;

/**
 * Pago en efectivo: es válido si el monto recibido alcanza para el total
 * y al procesarse muestra el cambio.
 */
// [GEN-01] Form Template Method: solo da su validación y sus mensajes; los pasos están en PagoBase
public class PagoEfectivo extends PagoBase {
    private double montoRecibido;

    public double getMontoRecibido() { return montoRecibido; }
    public void setMontoRecibido(double monto) { this.montoRecibido = monto; }

    /** {@inheritDoc} Es válido si el monto recibido cubre el total. */
    @Override
    protected boolean esValido(double monto) {
        return montoRecibido >= monto;
    }

    /** {@inheritDoc} */
    @Override
    protected String mensajeError() {
        return "Efectivo insuficiente";
    }

    /** {@inheritDoc} Además del total, muestra el cambio. */
    @Override
    protected void imprimirConfirmacion(double monto) {
        System.out.println("Pago en efectivo procesado: $" + monto);
        System.out.println("   Cambio: $" + calcularCambio(monto));
    }

    public double calcularCambio(double monto) {
        return montoRecibido - monto;
    }
}
