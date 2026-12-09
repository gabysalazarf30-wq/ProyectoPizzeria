package service;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerPedidos {

    @FXML
    public Label pedidos;

    FontIcon icoCarrito = new FontIcon(FontAwesomeSolid.SHOPPING_CART);

    public void initialize() {

        icoCarrito.setIconSize(22);
        icoCarrito.setIconColor(Color.web("#800000"));

        pedidos.setGraphic(icoCarrito);
    }
}
