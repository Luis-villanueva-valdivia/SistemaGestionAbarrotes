package com.tienda.producto;

import java.util.Objects;

// [DAT-01] Replace Data Value with Object: encapsula la fecha de vencimiento en su propia clase
/**
 * Representa la fecha de vencimiento de un producto
 */
public class Vencimiento {
    private final String fecha;

    /**
     * Construye un objeto de vencimiento a partir de una cadena de texto.
     *
     * @param fecha cadena que representa la fecha de vencimiento
     */
    public Vencimiento(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la fecha de vencimiento en texto
     *
     * @return fecha de vencimiento
     */
    public String getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return fecha;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vencimiento that = (Vencimiento) o;
        return Objects.equals(fecha, that.fecha);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha);
    }
}