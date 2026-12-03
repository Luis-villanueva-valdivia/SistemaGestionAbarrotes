package com.tienda.ui;

import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

// [GRA-01] Separar dominio de la presentación: método común de las pantallas de JavaFX
/**
 * Utilidades compartidas por las pantallas de JavaFX.
 */
public final class TablaUtil {

    private TablaUtil() {
    }

    /**
     * Crea una columna de tabla ligada a una propiedad del modelo.
     *
     * @param titulo    texto del encabezado de la columna
     * @param propiedad nombre de la propiedad del modelo que muestra la columna
     * @param ancho     ancho preferido de la columna, en píxeles
     * @param <T>       tipo de las filas de la tabla
     * @return la columna configurada
     */
    public static <T> TableColumn<T, Object> crearColumna(String titulo, String propiedad, int ancho) {
        TableColumn<T, Object> columna = new TableColumn<>(titulo);
        columna.setCellValueFactory(new PropertyValueFactory<>(propiedad));
        columna.setPrefWidth(ancho);
        return columna;
    }
}
