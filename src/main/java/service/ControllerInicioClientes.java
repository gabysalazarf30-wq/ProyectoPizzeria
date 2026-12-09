package service;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;

public class ControllerInicioClientes {

    @FXML
    public VBox drawer;

    @FXML
    public StackPane cargarcontenedores;

    FontIcon icoInicio = new FontIcon(FontAwesomeSolid.HOME);
    FontIcon icoCarta = new FontIcon(FontAwesomeSolid.BOOK_OPEN);
    FontIcon icoPedidos = new FontIcon(FontAwesomeSolid.SHOPPING_BAG);
    FontIcon icoPerfil = new FontIcon(FontAwesomeSolid.ADDRESS_CARD);
    FontIcon icoCerrarSesion = new FontIcon(FontAwesomeSolid.SIGN_OUT_ALT);

    @FXML
    public Button inicio, carta, misPedidos, miPerfil, cerrarSesion;

    @FXML
    public void initialize() {
        drawer.setVisible(false);

        icoInicio.setIconSize(18);
        icoInicio.setIconColor(Color.WHITE);

        icoCarta.setIconSize(18);
        icoCarta.setIconColor(Color.WHITE);

        icoPedidos.setIconSize(18);
        icoPedidos.setIconColor(Color.WHITE);

        icoPerfil.setIconSize(18);
        icoPerfil.setIconColor(Color.WHITE);

        icoCerrarSesion.setIconSize(18);
        icoCerrarSesion.setIconColor(Color.WHITE);

        inicio.setGraphic(icoInicio);
        carta.setGraphic(icoCarta);
        misPedidos.setGraphic(icoPedidos);
        miPerfil.setGraphic(icoPerfil);
        cerrarSesion.setGraphic(icoCerrarSesion);
    }

    @FXML
    public void mostrarDrawer(ActionEvent actionEvent) {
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

            cargarcontenedores.getChildren().clear();

            cargarcontenedores.getChildren().add(vista);
        } catch (IOException e) {
        }

    }

    public void mostrarInicio(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/principalClientes.fxml");
    }

    public void mostrarCarta(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/carta.fxml");
    }

    public void mostrarMisPedidos(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/misPedidos.fxml");
    }

    public void mostrarMiPerfil(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/perfilCliente.fxml");
    }

    public void mostrarCerrarSesion(ActionEvent actionEvent) {

        cargarVista("/com/example/PizzeriaGabriela/inicioSesion.fxml");


    }
}
