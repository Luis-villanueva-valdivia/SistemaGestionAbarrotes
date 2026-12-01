package com.tienda.ui;

import com.tienda.producto.ProductoModel;
import com.tienda.venta.VentaController;
import com.tienda.venta.VentaException;
import com.tienda.venta.VentaModel;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Pestaña de ventas de la interfaz gráfica.
 *
 * <p>Solo arma los controles, lee lo que escribe el cajero y muestra el carrito,
 * el total y el ticket. Las reglas (stock, cliente por teléfono, descuento, pago
 * y ticket) las resuelve {@link VentaController}; no crea ni usa ningún DAO.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la pestaña sale de JavaFXApp y delega las reglas en VentaController
public class VentasPane {

    private final VentaController ventaController;

    /**
     * Crea la pestaña de ventas.
     *
     * @param ventaController controlador de ventas creado con el constructor
     *                        completo (DAO de ventas, de productos y controlador
     *                        de clientes); no debe ser {@code null}
     */
    public VentasPane(VentaController ventaController) {
        this.ventaController = ventaController;
    }

    /**
     * Arma el contenido de la pestaña: el formulario, el carrito, el total y el
     * área del ticket.
     *
     * @return el panel listo para ponerse dentro de la pestaña "Ventas"
     */
    public BorderPane crear() {
        TableView<ProductoModel> cartTable = new TableView<>();
        cartTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        cartTable.getColumns().addAll(
                TablaUtil.crearColumna("ID", "id", 60),
                TablaUtil.crearColumna("Producto", "nombre", 260),
                TablaUtil.crearColumna("Cantidad", "cantidad", 110),
                TablaUtil.crearColumna("Precio unitario", "precio", 120)
        );

        TableColumn<ProductoModel, String> subtotalColumn = new TableColumn<>("Subtotal");
        subtotalColumn.setCellValueFactory(cell -> new SimpleStringProperty(
                String.format("%.2f", ventaController.calcularSubtotal(cell.getValue()))
        ));
        subtotalColumn.setPrefWidth(120);
        cartTable.getColumns().add(subtotalColumn);

        ObservableList<ProductoModel> cartItems = FXCollections.observableArrayList();
        cartTable.setItems(cartItems);

        TextField productIdField = new TextField();
        TextField quantityField = new TextField();
        ComboBox<String> paymentMethod = new ComboBox<>(FXCollections.observableArrayList("Efectivo", "Tarjeta"));
        paymentMethod.setValue("Efectivo");
        TextField paymentDataField = new TextField();
        paymentDataField.setPromptText("Monto recibido");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Teléfono del cliente (opcional)");
        Label totalLabel = new Label("Total: $0.00");
        TextArea ticketArea = new TextArea();
        ticketArea.setEditable(false);
        ticketArea.setWrapText(true);

        productIdField.setPromptText("ID producto");
        quantityField.setPromptText("Cantidad");

        paymentMethod.setOnAction(event -> {
            if (paymentMethod.getValue().equals("Efectivo")) {
                paymentDataField.setPromptText("Monto recibido");
            } else {
                paymentDataField.setPromptText("Número de tarjeta");
            }
        });

        Button addButton = new Button("Agregar al carrito");
        addButton.setOnAction(event -> {
            try {
                int productId = Integer.parseInt(productIdField.getText().trim());
                int quantity = Integer.parseInt(quantityField.getText().trim());
                ProductoModel item = ventaController.prepararArticulo(productId, quantity);
                cartItems.add(item);
                productIdField.clear();
                quantityField.clear();
                actualizarTotal(cartItems, totalLabel);
            } catch (NumberFormatException e) {
                ticketArea.setText("ID y cantidad deben ser números válidos.");
            } catch (VentaException e) {
                ticketArea.setText(e.getMessage());
            }
        });

        Button removeByIdButton = new Button("Eliminar artículo por ID");
        removeByIdButton.setOnAction(ev -> {
            TextInputDialog idD = new TextInputDialog();
            idD.setHeaderText("ID producto a eliminar (del carrito):");
            idD.showAndWait().ifPresent(idStr -> {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    boolean removed = cartItems.removeIf(p -> p.getId() == id);
                    if (!removed) {
                        ticketArea.setText("No se encontró artículo con ID " + id + " en el carrito.");
                    } else {
                        actualizarTotal(cartItems, totalLabel);
                        ticketArea.setText("Artículo(s) con ID " + id + " eliminados del carrito.");
                    }
                } catch (NumberFormatException ex) {
                    new Alert(AlertType.ERROR, "ID inválido").show();
                }
            });
        });

        Button sellButton = new Button("Registrar venta");
        sellButton.setOnAction(event -> {
            VentaModel venta;
            try {
                venta = ventaController.prepararVenta(cartItems,
                        phoneField.getText().trim(),
                        paymentMethod.getValue(),
                        paymentDataField.getText().trim());
            } catch (VentaException e) {
                ticketArea.setText(e.getMessage());
                return;
            }

            ventaController.registrarVenta(venta);
            ticketArea.setText(ventaController.generarTextoTicket(cartItems, venta));
            cartItems.clear();
            actualizarTotal(cartItems, totalLabel);
            phoneField.clear();
            paymentDataField.clear();
        });

        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.add(new Label("ID producto:"), 0, 0);
        form.add(productIdField, 1, 0);
        form.add(new Label("Cantidad:"), 2, 0);
        form.add(quantityField, 3, 0);
        form.add(addButton, 4, 0);
        form.add(new Label("Pago:"), 0, 1);
        form.add(paymentMethod, 1, 1);
        form.add(paymentDataField, 2, 1, 2, 1);
        form.add(new Label("Teléfono:"), 0, 2);
        form.add(phoneField, 1, 2, 2, 1);
        form.add(sellButton, 4, 1);
        form.add(removeByIdButton, 4, 2);

        VBox leftPane = new VBox(14, form, totalLabel, cartTable);
        leftPane.setPadding(new Insets(12));
        leftPane.getStyleClass().add("card");
        leftPane.setFillWidth(true);
        VBox.setVgrow(cartTable, Priority.ALWAYS);

        VBox ticketPane = new VBox(12, new Label("Resumen de la venta"), ticketArea);
        ticketPane.setPadding(new Insets(12));
        ticketPane.getStyleClass().add("card");
        ticketArea.setPrefRowCount(18);
        ticketArea.setPromptText("Aquí se mostrará el ticket de venta...");
        VBox.setVgrow(ticketArea, Priority.ALWAYS);

        HBox mainContent = new HBox(14, leftPane, ticketPane);
        mainContent.setFillHeight(true);
        HBox.setHgrow(leftPane, Priority.ALWAYS);
        HBox.setHgrow(ticketPane, Priority.ALWAYS);

        return new BorderPane(mainContent);
    }

    private void actualizarTotal(ObservableList<ProductoModel> cartItems, Label label) {
        double total = ventaController.calcularSubtotal(cartItems);
        label.setText("Total: $" + String.format("%.2f", total));
    }
}
