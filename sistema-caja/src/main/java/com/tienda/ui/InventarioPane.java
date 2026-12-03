package com.tienda.ui;

import com.tienda.inventario.TipoMovimiento;
import com.tienda.producto.CodigoProducto;
import com.tienda.inventario.MovimientoController;
import com.tienda.producto.ProductoModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * Pestaña de producto e inventario de la interfaz gráfica.
 *
 * <p>Solo pide y muestra datos. Las reglas (normalizar el tipo de movimiento,
 * armar el movimiento con su fecha) y el acceso a datos están en
 * {@link MovimientoController}; no crea ni usa ningún DAO.</p>
 */
// [GRA-01] Separar dominio de la presentación (Separate Domain from Presentation): la pestaña sale de JavaFXApp y usa MovimientoController en lugar de ProductoDAO y MovimientoDAO
public class InventarioPane {

    private final MovimientoController movimientoController;

    /**
     * Crea la pestaña de inventario.
     *
     * @param movimientoController controlador de productos y movimientos; no debe ser {@code null}
     */
    public InventarioPane(MovimientoController movimientoController) {
        this.movimientoController = movimientoController;
    }

    /**
     * Arma el contenido de la pestaña: la tabla de productos y los botones de
     * agregar, editar, eliminar, registrar movimiento y buscar. Al terminar
     * carga el inventario, como antes.
     *
     * @return el panel listo para ponerse dentro de la pestaña "Inventario"
     */
    public BorderPane crear() {
        TableView<ProductoModel> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(
                TablaUtil.crearColumna("ID", "id", 60),
                TablaUtil.crearColumna("Nombre", "nombre", 220),
                TablaUtil.crearColumna("Precio", "precio", 100),
                TablaUtil.crearColumna("Cantidad", "cantidad", 90),
                TablaUtil.crearColumna("Código", "codigo", 120),
                TablaUtil.crearColumna("Proveedor", "proveedor", 160),
                TablaUtil.crearColumna("Categoría", "categoria", 150)
        );

        Button refresh = new Button("Refrescar inventario");
        refresh.setOnAction(event -> table.getItems().setAll(movimientoController.listarProductos()));

        Button add = new Button("Agregar producto");
        add.setOnAction(e -> {
            TextInputDialog dn = new TextInputDialog(); dn.setHeaderText("Nombre:");
            dn.showAndWait().ifPresent(nombre -> {
                try {
                    TextInputDialog dp = new TextInputDialog(); dp.setHeaderText("Precio:");
                    dp.showAndWait().ifPresent(pre -> {
                        TextInputDialog dc = new TextInputDialog(); dc.setHeaderText("Cantidad:");
                        dc.showAndWait().ifPresent(cant -> {
                            ProductoModel p = new ProductoModel();
                            p.setNombre(nombre);
                            try { p.setPrecio(Double.parseDouble(pre.trim())); } catch (Exception ex) {}
                            try { p.setCantidad(Integer.parseInt(cant.trim())); } catch (Exception ex) {}
                            TextInputDialog dCodigo = new TextInputDialog(); dCodigo.setHeaderText("Código (opcional):");
                            dCodigo.showAndWait().ifPresent(code -> p.setCodigo(new CodigoProducto(code.trim())));
                            TextInputDialog dProv = new TextInputDialog(); dProv.setHeaderText("Proveedor (opcional):");
                            dProv.showAndWait().ifPresent(prov -> p.setProveedor(prov.trim()));
                            TextInputDialog dCat = new TextInputDialog(); dCat.setHeaderText("Categoría (opcional):");
                            dCat.showAndWait().ifPresent(cat -> p.setCategoria(cat.trim()));
                            movimientoController.agregarProducto(p); refresh.fire();
                        });
                    });
                } catch (Exception ex) { new Alert(AlertType.ERROR, "Entrada inválida").show(); }
            });
        });

        Button edit = new Button("Editar producto");
        edit.setOnAction(e -> {
            TextInputDialog idD = new TextInputDialog(); idD.setHeaderText("ID producto a editar:");
            idD.showAndWait().ifPresent(idStr -> {
                try {
                    int id = Integer.parseInt(idStr.trim());
                    ProductoModel p = movimientoController.buscarProductoPorId(id);
                    if (p == null) { new Alert(AlertType.INFORMATION, "Producto no encontrado").show(); return; }
                    TextInputDialog nn = new TextInputDialog(p.getNombre()); nn.setHeaderText("Nombre:");
                    nn.showAndWait().ifPresent(nombre -> { p.setNombre(nombre);
                        TextInputDialog pp = new TextInputDialog(String.valueOf(p.getPrecio())); pp.setHeaderText("Precio:");
                        pp.showAndWait().ifPresent(pre -> { try { p.setPrecio(Double.parseDouble(pre.trim())); } catch (Exception ex) {};
                            TextInputDialog pc = new TextInputDialog(p.getCodigo() == null ? "" : p.getCodigo().getValor()); pc.setHeaderText("Código (opcional):");
                            pc.showAndWait().ifPresent(code -> p.setCodigo(new CodigoProducto(code.trim())));
                            TextInputDialog prov = new TextInputDialog(p.getProveedor() == null ? "" : p.getProveedor()); prov.setHeaderText("Proveedor (opcional):");
                            prov.showAndWait().ifPresent(pr -> p.setProveedor(pr.trim()));
                            TextInputDialog cat = new TextInputDialog(p.getCategoria() == null ? "" : p.getCategoria()); cat.setHeaderText("Categoría (opcional):");
                            cat.showAndWait().ifPresent(ca -> p.setCategoria(ca.trim()));
                            movimientoController.actualizarProducto(p); refresh.fire(); });
                    });
                } catch (NumberFormatException ex) { new Alert(AlertType.ERROR, "ID inválido").show(); }
            });
        });

        Button del = new Button("Eliminar producto");
        del.setOnAction(e -> {
            TextInputDialog idD = new TextInputDialog(); idD.setHeaderText("ID producto a eliminar:");
            idD.showAndWait().ifPresent(idStr -> { try { movimientoController.eliminarProducto(Integer.parseInt(idStr.trim())); refresh.fire(); } catch (Exception ex) { new Alert(AlertType.ERROR, "ID inválido").show(); } });
        });

        Button mov = new Button("Registrar movimiento");
        mov.setOnAction(e -> {
            TextInputDialog pid = new TextInputDialog(); pid.setHeaderText("ID producto:");
            pid.showAndWait().ifPresent(pidStr -> {
                TextInputDialog tt = new TextInputDialog(); tt.setHeaderText("Tipo (ENTRADA/SALIDA):");
                tt.showAndWait().ifPresent(tipo -> {
                    TipoMovimiento tipoNorm = movimientoController.normalizarTipoMovimiento(tipo);
                    if (tipoNorm == null) {
                        new Alert(AlertType.ERROR, "Tipo inválido. Use ENTRADA o SALIDA.").show();
                        return;
                    }
                    TextInputDialog cq = new TextInputDialog(); cq.setHeaderText("Cantidad:");
                    cq.showAndWait().ifPresent(cqStr -> {
                        try {
                            movimientoController.registrarMovimiento(Integer.parseInt(pidStr.trim()), tipoNorm, Integer.parseInt(cqStr.trim()));
                            new Alert(AlertType.INFORMATION, "Movimiento registrado").show();
                        } catch (Exception ex) { new Alert(AlertType.ERROR, "Entrada inválida").show(); }
                    });
                });
            });
        });

        HBox btns = new HBox(8, refresh, add, edit, del, mov);
        btns.setAlignment(Pos.CENTER_LEFT);

        Button search = new Button("Buscar producto");
        search.setOnAction(ev -> {
            TextInputDialog tipoD = new TextInputDialog(); tipoD.setHeaderText("Buscar por: id/codigo/categoria");
            tipoD.showAndWait().ifPresent(tipo -> {
                String t = tipo.trim().toLowerCase();
                if (t.equals("id")) {
                    TextInputDialog idD = new TextInputDialog(); idD.setHeaderText("ID:");
                    idD.showAndWait().ifPresent(idStr -> {
                        try {
                            int id = Integer.parseInt(idStr.trim());
                            table.getItems().setAll(movimientoController.buscarPorId(id));
                        } catch (NumberFormatException ex) { new Alert(AlertType.ERROR, "ID inválido").show(); }
                    });
                } else if (t.equals("codigo")) {
                    TextInputDialog cD = new TextInputDialog(); cD.setHeaderText("Código:");
                    cD.showAndWait().ifPresent(code -> table.getItems().setAll(movimientoController.buscarPorCodigo(code.trim())));
                } else if (t.equals("categoria")) {
                    TextInputDialog cD = new TextInputDialog(); cD.setHeaderText("Categoría (parcial):");
                    cD.showAndWait().ifPresent(cat -> table.getItems().setAll(movimientoController.buscarPorCategoria(cat.trim())));
                } else {
                    new Alert(AlertType.INFORMATION, "Opción inválida. Use id, codigo o categoria.").show();
                }
            });
        });

        VBox main = new VBox(10, btns, search, table);
        main.setPadding(new Insets(18));
        main.getStyleClass().add("card");
        main.setFillWidth(true);
        VBox.setVgrow(table, Priority.ALWAYS);
        refresh.fire();

        return new BorderPane(main);
    }
}