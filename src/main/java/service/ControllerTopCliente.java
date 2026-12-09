package service;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerTopCliente {

    @FXML
    public Label clientes;
    FontIcon icoCopa = new FontIcon(FontAwesomeSolid.TROPHY);

    @FXML
    public void initialize() {

        icoCopa.setIconSize(22);
        icoCopa.setIconColor(Color.web("#800000"));

        clientes.setGraphic(icoCopa);
    }
}
