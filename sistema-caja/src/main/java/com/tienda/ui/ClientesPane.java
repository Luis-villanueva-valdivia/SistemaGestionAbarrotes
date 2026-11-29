package com.tienda.ui;

import com.tienda.cliente.ClienteController;
import com.tienda.cliente.ClienteModel;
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
 * Panel de interfaz gráfica JavaFX para la gestión de clientes.
 */
// [GRA-01] Separar dominio de la presentación

public class ClientesPane extends BorderPane {

    private final ClienteController clienteController;

    /**
     * Construye el panel de clientes conectado al controlador indicado.
     *
     * @param clienteController controlador del módulo de clientes
     */
    public ClientesPane(ClienteController clienteController) {
        this.clienteController = clienteController;
        inicializarUI();
    }

    private void inicializarUI() {
        TableView<ClienteModel> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                createColumn("ID", "id", 60),
                createColumn("Nombre", "nombre", 200),
                createColumn("Dirección", "direccion", 250),
                createColumn("Teléfono", "telefono", 140),
                createColumn("Email", "email", 200)
        );

        Button refresh = new Button("Refrescar");
        refresh.setOnAction(event -> table.getItems().setAll(clienteController.listarTodos()));

        Button add = new Button("Agregar cliente");
        add.setOnAction(e -> {
            TextInputDialog d = new TextInputDialog();
            d.setHeaderText("Ingrese nombre:");
            d.showAndWait().ifPresent(nombre -> {
                TextInputDialog d2 = new TextInputDialog(); d2.setHeaderText("Ingrese email:");
                d2.showAndWait().ifPresent(email -> {
                    TextInputDialog d3 = new TextInputDialog(); d3.setHeaderText("Ingrese teléfono:");
                    d3.showAndWait().ifPresent(tel -> {
                        TextInputDialog d4 = new TextInputDialog(); d4.setHeaderText("Ingrese dirección:");
                        d4.showAndWait().ifPresent(dir -> {
                            com.tienda.cliente.ClienteModel c = new com.tienda.cliente.ClienteModel();
                            c.setNombre(nombre); c.setEmail(email); c.setTelefono(tel); c.setDireccion(dir);
                            clienteController.registrarCliente(c);
                            refresh.fire();
                        });
                    });
                });
            });
        });

        Button edit = new Button("Editar cliente");
        edit.setOnAction(e -> {
            TextInputDialog idDialog = new TextInputDialog(); idDialog.setHeaderText("ID cliente a editar:");
            idDialog.showAndWait().ifPresent(idStr -> {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    com.tienda.cliente.ClienteModel c = clienteController.buscarCliente(id);
                    if (c == null) { new Alert(AlertType.INFORMATION, "Cliente no encontrado").show(); return; }
                    TextInputDialog dn = new TextInputDialog(c.getNombre()); dn.setHeaderText("Nombre:");
                    dn.showAndWait().ifPresent(nombre -> { c.setNombre(nombre);
                        TextInputDialog de = new TextInputDialog(c.getEmail()); de.setHeaderText("Email:");
                        de.showAndWait().ifPresent(email -> { c.setEmail(email);
                            TextInputDialog dt = new TextInputDialog(c.getTelefono()); dt.setHeaderText("Teléfono:");
                            dt.showAndWait().ifPresent(tel -> { c.setTelefono(tel);
                                TextInputDialog dd = new TextInputDialog(c.getDireccion()); dd.setHeaderText("Dirección:");
                                dd.showAndWait().ifPresent(dir -> { c.setDireccion(dir); clienteController.actualizarCliente(c); refresh.fire(); });
                            });
                        });
                    });
                } catch (NumberFormatException ex) { new Alert(AlertType.ERROR, "ID inválido").show(); }
            });
        });

        Button del = new Button("Eliminar cliente");
        del.setOnAction(e -> {
            TextInputDialog idDialog = new TextInputDialog(); idDialog.setHeaderText("ID cliente a eliminar:");
            idDialog.showAndWait().ifPresent(idStr -> {
                try { int id = Integer.parseInt(idStr.trim()); clienteController.eliminarCliente(id); refresh.fire(); }
                catch (NumberFormatException ex) { new Alert(AlertType.ERROR, "ID inválido").show(); }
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

        setCenter(main);
    }
        private <T> TableColumn<T, Object> createColumn(String title, String property, int width) {
        TableColumn<T, Object> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(width);
        return column;
    }

}