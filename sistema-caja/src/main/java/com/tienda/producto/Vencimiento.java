package com.tienda.producto;

import java.util.Objects;

// [DAT-01] Replace Data Value with Object: encapsula la fecha de vencimiento en su propia clase
/**
 * Representa la fecha de vencimiento de un producto.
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
     * Obtiene la fecha de vencimiento en texto.
     *
     * @return fecha de vencimiento
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Devuelve la fecha de vencimiento en texto, tal como se guardó.
     *
     * @return la fecha de vencimiento en texto
     */
    @Override
    public String toString() {
        return fecha;
    }

    /**
     * Compara dos objetos por su texto: son iguales si guardan el mismo valor.
     *
     * @param o objeto a comparar
     * @return {@code true} si {@code o} es del mismo tipo y tiene el mismo texto
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vencimiento that = (Vencimiento) o;
        return Objects.equals(fecha, that.fecha);
    }

    /**
     * Calcula el código hash a partir del texto, igual que {@link #equals(Object)}.
     *
     * @return el código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(fecha);
    }
}