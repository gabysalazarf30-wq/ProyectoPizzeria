package service;

import entity.PizzasEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import modelo.ConexionBD;
import modelo.PizzasDAO;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;
import org.kordamp.ikonli.javafx.FontIcon;

import java.io.IOException;
import java.sql.SQLException;


public class ControllerAgregarPizza {

    @FXML
    public TextField nombre, descripcion, precio, urlImagen;
    @FXML
    public Button IcoVolver;
    FontIcon volverIco = new FontIcon(FontAwesomeSolid.ARROW_LEFT);

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    PizzasDAO pizzasDAO;


    public void initialize() {

        pizzasDAO = new PizzasDAO(new ConexionBD());

        volverIco.setIconSize(18);
        volverIco.setIconColor(Color.web("#800000"));

        IcoVolver.setGraphic(volverIco);


    }


    public void agregarPizza(ActionEvent mouseEvent) throws SQLException {

        String nom = nombre.getText().trim();
        String descri = descripcion.getText().trim();
        String prec = precio.getText().trim();
        String urlImag = urlImagen.getText().trim();

        if (nom.isEmpty() || descri.isEmpty() || prec.isEmpty() || urlImag.isEmpty()){

            alert.setContentText("Los campos no pueden estar vacio");
            alert.showAndWait();
            return;
        }

        double preci = validarPrecio(prec);

        if (preci == -1) {
            return;
        }

        PizzasEntity nuevaPizza = new PizzasEntity(0,nom,descri,preci,urlImag,true);

        boolean esPizza = pizzasDAO.agregarPizza(nuevaPizza);

        if (esPizza){

            alert.setContentText("Pizza registrada");
            alert.showAndWait();

        }else {

            alert.setContentText("Error no se pudo registrar la Pizza");
            alert.showAndWait();
        }
        
    }

    public double validarPrecio(String prec){

        try {
            double precio = Double.parseDouble(prec.replace(",", "."));

            if (precio <= 0) {
                alert.setContentText("El precio debe ser mayor que cero");
                alert.showAndWait();
                return -1;
            }

            return precio;

        } catch (NumberFormatException e) {
            alert.setContentText("Introduce un precio válido");
            alert.showAndWait();
            return -1;
        }
    }

    public void volverGestionPizza(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/pizza.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("La Pizzeria Napolitana");
        stage.setScene(scene);
        stage.show();
    }
}
