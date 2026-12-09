package service;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;
import javafx.scene.paint.Color;

import java.io.IOException;


public class ControllerInicioPro {

    @FXML
    public VBox drawer;
    @FXML
    public StackPane cargarContenedores;

    FontIcon icoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon icoPizzas = new FontIcon(FontAwesomeSolid.PIZZA_SLICE);
    FontIcon icoClientes = new FontIcon(FontAwesomeSolid.USER);
    FontIcon icoTopClientes = new FontIcon(FontAwesomeSolid.TROPHY);
    FontIcon icoPedidos = new FontIcon(FontAwesomeSolid.RECEIPT);
    FontIcon icoCerrarSesion = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);

    @FXML
    public Button inicio, pizzas, clientes, topClientes, pedidos, cerrarSesion ;

    @FXML
    public void initialize() {
        drawer.setVisible(false);

        icoInicio.setIconSize(18);
        icoInicio.setIconColor(Color.WHITE);

        icoPizzas.setIconSize(18);
        icoPizzas.setIconColor(Color.WHITE);

        icoClientes.setIconSize(18);
        icoClientes.setIconColor(Color.WHITE);

        icoTopClientes.setIconSize(18);
        icoTopClientes.setIconColor(Color.WHITE);

        icoPedidos.setIconSize(18);
        icoPedidos.setIconColor(Color.WHITE);

        icoCerrarSesion.setIconSize(18);
        icoCerrarSesion.setIconColor(Color.WHITE);

        inicio.setGraphic(icoInicio);
        pizzas.setGraphic(icoPizzas);
        clientes.setGraphic(icoClientes);
        topClientes.setGraphic(icoTopClientes);
        pedidos.setGraphic(icoPedidos);
        cerrarSesion.setGraphic(icoCerrarSesion);
    }

    @FXML
    public void mostraDrawer(ActionEvent actionEvent) {
        boolean mostrar = !drawer.isVisible();

        drawer.setVisible(mostrar);
    }

    public void cerrarDrawer(MouseEvent mouseEvent) {

        if (drawer.isVisible()) {

            drawer.setVisible(false);
        }
    }

    private void cargarVista(String ruta) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(ruta));
            Parent vista = loader.load();

            cargarContenedores.getChildren().clear();

            cargarContenedores.getChildren().add(vista);
        } catch (IOException e) {
        }

    }

    public void mostrarInicio(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/inicio.fxml");

    }

    public void mostrarPizza(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/pizza.fxml");
    }

    public void mostrarClientes(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/listadoClientes.fxml");
    }

    public void mostrarTopClientes(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/topClientes.fxml");
    }

    public void MostrarPedidos(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/pedidos.fxml");
    }

    public void cerrarSesion(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/inicioSesion.fxml");

    }
}
