package com.tienda.producto;

import java.util.Objects;

// [DAT-01] Replace Data Value with Object: encapsula el código del producto en su propia clase
/**
 * Representa el código identificador de un producto.
 */
public class CodigoProducto {
    private final String valor;

    /**
     * Construye un objeto de código de producto a partir de una cadena de texto.
     *
     * @param valor cadena que representa el código del producto
     */
    public CodigoProducto(String valor) {
        this.valor = valor;
    }

    /**
     * Obtiene el valor en texto del código del producto.
     *
     * @return valor del código
     */
    public String getValor() {
        return valor;
    }

    /**
     * Devuelve el código en texto, tal como se guardó.
     *
     * @return el código en texto
     */
    @Override
    public String toString() {
        return valor;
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
        CodigoProducto that = (CodigoProducto) o;
        return Objects.equals(valor, that.valor);
    }

    /**
     * Calcula el código hash a partir del texto, igual que {@link #equals(Object)}.
     *
     * @return el código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
}