package service;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import org.kordamp.ikonli.javafx.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;


public class ControllerClientes {

    @FXML
    public Label listadoClientes;
    @FXML
    public TextField buscarCliente;
    FontIcon icoClientes = new FontIcon(FontAwesomeSolid.USERS);
    FontIcon icoBusqueda = new FontIcon(FontAwesomeSolid.SEARCH);

    public void initialize() {

        icoClientes.setIconSize(18);
        icoClientes.setIconColor(Color.web("#800000"));

        icoBusqueda.setIconSize(22);
        icoBusqueda.setIconColor(Color.GRAY);

        listadoClientes.setGraphic(icoClientes);
        buscarCliente.setShape(icoBusqueda);
    }
}
