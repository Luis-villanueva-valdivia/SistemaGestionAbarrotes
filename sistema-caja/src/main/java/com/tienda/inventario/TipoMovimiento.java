package com.tienda.inventario;

// [DAT-05] Replace Type Code with Class: reemplaza los códigos de texto del tipo de movimiento por un enum
/**
 * Representa los tipos de movimiento de inventario permitidos en el sistema.
 */
public enum TipoMovimiento {
    ENTRADA,
    SALIDA,
    AJUSTE;

    /**
     * Convierte una cadena de texto en su constante {@link TipoMovimiento} correspondiente.
     *
     * @param valor texto del tipo de movimiento
     * @return constante de {@link TipoMovimiento} correspondiente, o {@link #AJUSTE} por defecto
     */
    public static TipoMovimiento desdeTexto(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return AJUSTE;
        }
       try {
          return TipoMovimiento.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
          return AJUSTE;
        }
        
    }
}
