package com.tienda.ui;

import java.util.List;

import com.tienda.cliente.ClienteController;
import com.tienda.cliente.ClienteDAO;
import com.tienda.inventario.MovimientoController;
import com.tienda.inventario.MovimientoDAO;
import com.tienda.producto.ProductoDAO;
import com.tienda.reporte.ReporteController;
import com.tienda.venta.VentaController;
import com.tienda.venta.VentaDAO;
import com.tienda.venta.VentaModel;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Aplicación de escritorio en JavaFX.
 *
 * <p>Arma la ventana principal con las pestañas de clientes, inventario, ventas,
 * promociones y reportes, y le pasa a cada pestaña su controlador.</p>
 */
public class JavaFXApp extends Application {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la pestaña sale de JavaFXApp y usa ClienteController en lugar de ClienteDAO
    private final ClienteController clienteController = new ClienteController(clienteDAO);
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): reportes usa ReporteController, no ReporteDAO
    private final ReporteController reporteController = new ReporteController();
    // [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): ventas usa VentaController y ClienteController, no ProductoDAO ni ClienteDAO
    // [LLA-11] Agregar parámetro (Add Parameter): VentaController recibe el MovimientoDAO
    private final VentaController ventaController =
            new VentaController(new VentaDAO(), new ProductoDAO(), new ClienteController(new ClienteDAO()), new MovimientoDAO());
    private final MovimientoController movimientoController = new MovimientoController(productoDAO, new MovimientoDAO());

    /**
     * Arma la ventana principal con sus pestañas y la muestra.
     *
     * @param primaryStage ventana principal que entrega JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(
                new Tab("Clientes", new ClientesPane(clienteController)),
                new Tab("Inventario", new InventarioPane(movimientoController).crear()),
                new Tab("Ventas", new VentasPane(ventaController).crear()),
                // [GRA-01] Separar dominio de la presentación.
                new Tab("Promociones", new PromocionesPane().crearVista()),
                new Tab("Reportes", new ReportesPane(reporteController).crear())
        );

        tabPane.getTabs().forEach(tab -> tab.setClosable(false));

        Label title = new Label("Sistema de Gestión de Abarrotes");
        title.getStyleClass().add("title");
        Label subtitle = new Label("Control completo de clientes, inventario, ventas y reportes");
        subtitle.getStyleClass().add("subtitle");
        Separator headerSeparator = new Separator();

        VBox headerBox = new VBox(6, title, subtitle, headerSeparator);
        headerBox.setPadding(new Insets(0, 0, 14, 0));

        BorderPane root = new BorderPane(tabPane);
        root.getStyleClass().add("root-pane");
        root.setPadding(new Insets(16));
        root.setTop(headerBox);

        Scene scene = new Scene(root, 1100, 760);
        scene.getStylesheets().add(getClass().getResource("/app.css").toExternalForm());
        primaryStage.setTitle("Sistema de Gestión de Abarrotes");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private String buildReport() {
        List<VentaModel> ventas = new VentaDAO().listarTodos();
        double totalVentas = ventas.stream().mapToDouble(VentaModel::getTotal).sum();
        return String.format("Ventas registradas: %d\nTotal facturado: $%.2f\n", ventas.size(), totalVentas);
    }

}
