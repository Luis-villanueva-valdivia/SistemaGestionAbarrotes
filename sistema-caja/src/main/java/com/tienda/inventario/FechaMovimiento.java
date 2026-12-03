package com.tienda.inventario;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Objects;

// [DAT-06] Replace Data Value with Object: encapsula la fecha y hora del movimiento en su propia clase
/**
 * Representa la fecha y hora en que se registra un movimiento de inventario.
 */
public class FechaMovimiento {
    private static final DateTimeFormatter FORMATO_POR_DEFECTO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime fechaHora;
    private final String valorOriginal;

    /**
     * Construye una fecha de movimiento a partir de un {@link LocalDateTime}.
     *
     * @param fechaHora fecha y hora del movimiento
     */
    public FechaMovimiento(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
        this.valorOriginal = fechaHora != null ? fechaHora.format(FORMATO_POR_DEFECTO) : null;
    }

    /**
     * Construye una fecha de movimiento a partir de una cadena de texto, conservando su formato.
     *
     * @param texto cadena con la fecha del movimiento
     */
    public FechaMovimiento(String texto) {
        this.valorOriginal = texto;
        this.fechaHora = intentarParsear(texto);
    }

    /**
     * Obtiene la fecha y hora como {@link LocalDateTime}, si pudo interpretarse.
     *
     * @return objeto {@link LocalDateTime} o {@code null} si el texto tenía otro formato
     */
    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    /**
     * Obtiene la representación en texto de la fecha con el formato original.
     *
     * @return texto formateado de la fecha
     */
    public String getValor() {
        return valorOriginal;
    }

    private static LocalDateTime intentarParsear(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDateTime.parse(texto.trim(), FORMATO_POR_DEFECTO);
        } catch (DateTimeParseException e) {
            try {
                return LocalDateTime.parse(texto.trim());
            } catch (DateTimeParseException ex) {
                return null;
            }
        }
    }

    /**
     * Devuelve la fecha en texto, tal como se guardó.
     *
     * @return la fecha en texto
     */
    @Override
    public String toString() {
        return valorOriginal;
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
        FechaMovimiento that = (FechaMovimiento) o;
        return Objects.equals(valorOriginal, that.valorOriginal);
    }

    /**
     * Calcula el código hash a partir del texto, igual que {@link #equals(Object)}.
     *
     * @return el código hash
     */
    @Override
    public int hashCode() {
        return Objects.hash(valorOriginal);
    }
}