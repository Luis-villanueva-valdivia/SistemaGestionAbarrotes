package com.tienda.ui;

import com.tienda.promocion.PromocionController;
import com.tienda.promocion.PromocionModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Vista JavaFX del módulo de promociones.
 *
 * <p>La vista muestra los datos y recibe las entradas del usuario. Las
 * operaciones del módulo se delegan en {@link PromocionController}.</p>
 */
// [GRA-01] Separar dominio de la presentación
public class PromocionesPane {

    private final PromocionController promocionController = new PromocionController();

    /**
     * Construye la pantalla de promociones.
     *
     * @return panel con la tabla y las acciones disponibles para promociones
     */
    public BorderPane crearVista() {
        TableView<PromocionModel> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                createColumn("ID", "id", 80),
                createColumn("Descripción", "descripcion", 320),
                createColumn("Descuento (%)", "porcentajeDescuento", 140)
        );

        Button refresh = new Button("Refrescar promociones");
        refresh.setOnAction(event -> table.getItems().setAll(promocionController.listarPromociones()));

        Button add = new Button("Agregar promocion");
        add.setOnAction(e -> {
            TextInputDialog d = new TextInputDialog();
            d.setHeaderText("Descripción:");
            d.showAndWait().ifPresent(desc -> {
                TextInputDialog p = new TextInputDialog();
                p.setHeaderText("Porcentaje (ej. 10):");
                p.showAndWait().ifPresent(por -> {
                    try {
                        PromocionModel promocion = new PromocionModel();
                        promocion.setDescripcion(desc);
                        promocion.setPorcentajeDescuento(Double.parseDouble(por.trim()));
                        promocionController.agregarPromocion(promocion);
                        refresh.fire();
                    } catch (Exception ex) {
                        new Alert(AlertType.ERROR, "Porcentaje inválido").show();
                    }
                });
            });
        });

        Button edit = new Button("Editar promocion");
        edit.setOnAction(e -> {
            TextInputDialog idD = new TextInputDialog();
            idD.setHeaderText("ID promocion a editar:");
            idD.showAndWait().ifPresent(idStr -> {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    TextInputDialog d = new TextInputDialog();
                    d.setHeaderText("Nueva descripción:");
                    d.showAndWait().ifPresent(desc -> {
                        TextInputDialog p = new TextInputDialog();
                        p.setHeaderText("Nuevo porcentaje:");
                        p.showAndWait().ifPresent(por -> {
                            try {
                                PromocionModel promocion = new PromocionModel();
                                promocion.setId(id);
                                promocion.setDescripcion(desc);
                                promocion.setPorcentajeDescuento(Double.parseDouble(por.trim()));
                                promocionController.actualizarPromocion(promocion);
                                refresh.fire();
                            } catch (Exception ex) {
                                new Alert(AlertType.ERROR, "Porcentaje inválido").show();
                            }
                        });
                    });
                } catch (NumberFormatException ex) {
                    new Alert(AlertType.ERROR, "ID inválido").show();
                }
            });
        });

        Button del = new Button("Eliminar promocion");
        del.setOnAction(e -> {
            TextInputDialog idD = new TextInputDialog();
            idD.setHeaderText("ID promocion a eliminar:");
            idD.showAndWait().ifPresent(idStr -> {
                try {
                    promocionController.eliminarPromocion(Integer.parseInt(idStr.trim()));
                    refresh.fire();
                } catch (Exception ex) {
                    new Alert(AlertType.ERROR, "ID inválido").show();
                }
            });
        });

        HBox btns = new HBox(8, refresh, add, edit, del);
        btns.setAlignment(Pos.CENTER_LEFT);

        VBox main = new VBox(10, btns, table);
        main.setPadding(new Insets(18));
        main.getStyleClass().add("card");
        main.setFillWidth(true);
        VBox.setVgrow(table, Priority.ALWAYS);
        refresh.fire();

        return new BorderPane(main);
    }

    private <T> TableColumn<T, Object> createColumn(String title, String property, int width) {
        TableColumn<T, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }
}
