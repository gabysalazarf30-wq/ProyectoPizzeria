package service;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

public class ControllerCarta {

    @FXML
    public Label carta;
    FontIcon icoCarta = new FontIcon(FontAwesomeSolid.BOOK_OPEN);


    public void initialize() {

        icoCarta.setIconSize(18);
        icoCarta.setIconColor(Color.web("#800000"));

        carta.setGraphic(icoCarta);
    }
}
