package service;

import entity.PizzasEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import modelo.ConexionBD;
import modelo.PizzasDAO;

import java.sql.SQLException;
import java.util.Locale;

public class ControllerAgregarPizza {

    @FXML
    public TextField nombre, descripcion, precio, urlImagen;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    PizzasDAO pizzasDAO;


    public void initialize() {

        pizzasDAO = new PizzasDAO(new ConexionBD());

    }


    public void agregarPizza(MouseEvent mouseEvent) throws SQLException {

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
}
