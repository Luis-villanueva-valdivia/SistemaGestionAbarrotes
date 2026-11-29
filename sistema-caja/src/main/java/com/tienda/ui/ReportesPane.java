package com.tienda.ui;

import java.util.List;

import com.tienda.reporte.ReporteController;
import com.tienda.reporte.ReporteModel;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Pestaña de reportes de la interfaz gráfica.
 *
 * <p>Solo arma los controles y muestra los resultados. Los datos los pide a
 * {@link ReporteController}, igual que la vista de consola; no crea ni usa
 * ningún DAO.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la pestaña sale de JavaFXApp y usa ReporteController en lugar de ReporteDAO
public class ReportesPane {

    private final ReporteController reporteController;

    /**
     * Crea la pestaña de reportes.
     *
     * @param reporteController controlador que entrega los reportes; no debe ser {@code null}
     */
    public ReportesPane(ReporteController reporteController) {
        this.reporteController = reporteController;
    }

    /**
     * Arma el contenido de la pestaña: la tabla, el selector de período y los
     * botones de cada reporte. Al terminar genera el reporte diario, como antes.
     *
     * @return el panel listo para ponerse dentro de la pestaña "Reportes"
     */
    public BorderPane crear() {
        TableView<ReporteModel> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
            createColumn("Período", "periodo", 200),
            createColumn("Cantidad Ventas", "cantidadVentas", 150),
            createColumn("Total", "totalVentas", 150)
        );

        ComboBox<String> periodCombo = new ComboBox<>(FXCollections.observableArrayList("Diario", "Semanal", "Mensual", "Anual"));
        periodCombo.setValue("Diario");

        Button generate = new Button("Generar Reporte");
        generate.setOnAction(event -> {
            String periodo = periodCombo.getValue().toLowerCase();
            List<ReporteModel> reporte = reporteController.ventasPorPeriodo(periodo);
            table.getItems().setAll(reporte);
        });

        Button invBtn = new Button("Reporte Inventario");
        invBtn.setOnAction(ev -> {
            List<ReporteModel> inv = reporteController.reporteInventario();
            table.getItems().setAll(inv);
        });

        Button prodById = new Button("Producto por ID");
        prodById.setOnAction(ev -> {
            TextInputDialog idD = new TextInputDialog(); idD.setHeaderText("ID producto:");
            idD.showAndWait().ifPresent(idStr -> { try { int id = Integer.parseInt(idStr.trim()); ReporteModel r = reporteController.productoPorId(id); if (r != null) table.getItems().setAll(r); else new Alert(AlertType.INFORMATION, "Sin resultados").show(); } catch (Exception ex) { new Alert(AlertType.ERROR, "ID inválido").show(); } });
        });

        Button byCat = new Button("Productos por categoría");
        byCat.setOnAction(ev -> {
            TextInputDialog catD = new TextInputDialog(); catD.setHeaderText("Categoría (parcial):");
            catD.showAndWait().ifPresent(cat -> table.getItems().setAll(reporteController.productosPorCategoria(cat)));
        });

        HBox controls = new HBox(10, new Label("Período:"), periodCombo, generate, invBtn, prodById, byCat);
        controls.setPadding(new Insets(0, 0, 10, 0));

        VBox main = new VBox(10, controls, table);
        main.setPadding(new Insets(18));
        main.getStyleClass().add("card");
        main.setFillWidth(true);
        VBox.setVgrow(table, Priority.ALWAYS);
        generate.fire();

        return new BorderPane(main);
    }

    private <T> TableColumn<T, Object> createColumn(String title, String property, int width) {
        TableColumn<T, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }
}
