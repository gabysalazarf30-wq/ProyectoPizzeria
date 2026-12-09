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

public class ControllerModificarPizza {

    @FXML
    private TextField nombre;

    @FXML
    private TextField descripcion;

    @FXML
    private TextField precio;

    @FXML
    private TextField urlImagen;

    private PizzasEntity pizzaSeleccionada;

    @FXML
    public Button IcoVolver;
    FontIcon volverIco = new FontIcon(FontAwesomeSolid.ARROW_LEFT);

    PizzasDAO pizzasDAO;
    Alert alert = new Alert(Alert.AlertType.INFORMATION);


    @FXML
    public void initialize() {

        pizzasDAO = new PizzasDAO(new ConexionBD());

        volverIco.setIconSize(18);
        volverIco.setIconColor(Color.web("#800000"));

        IcoVolver.setGraphic(volverIco);

    }

    public void recibirPizza(PizzasEntity pizza) {

        this.pizzaSeleccionada = pizza;

        nombre.setText(pizza.getNombre());
        descripcion.setText(pizza.getDescripcion());
        precio.setText(String.valueOf(pizza.getPrecio()));
        urlImagen.setText(pizza.getImagen());
    }

    public void modificarPizza(ActionEvent actionEvent) throws SQLException {

        String nom = nombre.getText().trim();
        String descrip = descripcion.getText().trim();
        String pre = precio.getText().trim();
        String imagen = urlImagen.getText().trim();

        if (nom.isEmpty() || descrip.isEmpty() || pre.isEmpty() || imagen.isEmpty()){

            alert.setContentText("Los campos no pueden estar vacio");
            alert.showAndWait();
            return;
        }

        double preci = validarPrecio(pre);

        if (preci == -1) {
            return;
        }

        pizzaSeleccionada.setNombre(nom);
        pizzaSeleccionada.setDescripcion(descrip);
        pizzaSeleccionada.setPrecio(preci);
        pizzaSeleccionada.setImagen(imagen);

        boolean esPizza = pizzasDAO.modificarPizza(pizzaSeleccionada);

        if (esPizza){

            alert.setContentText("Pizza Modificada");
            alert.showAndWait();

        }else {

            alert.setContentText("Error no se pudo Modificar la Pizza");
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

    public void volverAtras(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/pizza.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("La Pizzeria Napolitana");
        stage.setScene(scene);
        stage.show();
    }
}