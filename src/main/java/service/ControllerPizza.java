package service;

import entity.PedidosEntity;
import entity.PizzasEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import modelo.ConexionBD;
import modelo.PizzasDAO;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerPizza {

    @FXML
    public Button agregarPizza, editarPizza, borrarPizza;
    @FXML
    public TableView<PizzasEntity> tablaPizzas;
    @FXML
    public TableColumn<PizzasEntity, String> pizza;
    @FXML
    public TableColumn<PizzasEntity, String> precio;
    @FXML
    public TableColumn<PizzasEntity, String> stock;
    @FXML
    public TableColumn<PizzasEntity, Void> colAcciones;

    PizzasDAO pizzasDAO;

    FontIcon iconoMas = new FontIcon(FontAwesomeSolid.PLUS);

    public void initialize() {

        pizzasDAO = new PizzasDAO(new ConexionBD());

        iconoMas.setIconSize(18);
        iconoMas.setIconColor(Color.WHITE);

        agregarPizza.setGraphic(iconoMas);

        cargarPizzas();

        configurarColumnaAcciones();

    }

    private void cargarPizzas() {

        try {
            tablaPizzas.setItems(pizzasDAO.listarPizzas());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void configurarColumnaAcciones() {

        colAcciones.setCellFactory(param -> new TableCell<PizzasEntity, Void>() {

            private final Button btnEditar = new Button("✎");
            private final Button btnBorrar = new Button("🗑");
            private final HBox contenedor = new HBox(10, btnEditar, btnBorrar);

            {
                btnEditar.getStyleClass().add("btn-editar-borrar");
                btnBorrar.getStyleClass().add("btn-editar-borrar");

                btnEditar.setOnAction(event -> {
                    PizzasEntity pizza = getTableView().getItems().get(getIndex());
                    editarPizza(pizza);
                });

                btnBorrar.setOnAction(event -> {
                    PizzasEntity pizza = getTableView().getItems().get(getIndex());
                    borrarPizza(pizza);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : contenedor);
            }
        });
    }

    private void borrarPizza(PizzasEntity pizza) {

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Dar de baja pizza");
        confirmacion.setHeaderText("¿Deseas desactivar esta pizza?");
        confirmacion.setContentText(pizza.getNombre());

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                pizzasDAO.desactivarPizza(pizza.getId());

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void editarPizza(PizzasEntity pizza) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/modificarPizza.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("Pizzaria La Napolitana");
        stage.setScene(scene);
        stage.show();

    }

    public void agregarPizza(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/agregarPizza.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("Pizzaria La Napolitana");
        stage.setScene(scene);
        stage.show();
    }
}
