package service;

import entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import modelo.ConexionBD;
import modelo.UsuarioDAO;

import java.io.IOException;
import java.sql.SQLException;

public class ControllerInicioSesion {
    
    @FXML
    public TextField usuario;
    public PasswordField pass;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    UsuarioDAO usuarioDAO;

    @FXML
    public void initialize() {
        ConexionBD conexionBD = new ConexionBD();
        usuarioDAO = new UsuarioDAO(conexionBD);
    }

    public void loginInicio(ActionEvent actionEvent) throws IOException, SQLException {

        String user = usuario.getText().trim();
        String password =  pass.getText().trim();
        String ventana = "";

        if(user.isEmpty()){

            alert.setContentText("Debes ingresar un usuario");
            alert.showAndWait();
            return;

        } else if (password.isEmpty()) {

            alert.setContentText("Debes ingresar una contraseña");
            alert.showAndWait();
            return;
        }

        //Creamos el objecto y validamos que exista en la BD
        UsuarioEntity ue = usuarioDAO.consultarLogin(user, password);

        if (ue == null) {

            alert.setContentText("Usuario o contraseña incorrectos");
            alert.showAndWait();
            return;

        } else if (!ue.isActivo()) {

            alert.setContentText("El usuario está desactivado");
            alert.showAndWait();
            return;

        }
        //Validación para ver que tipo de usuario se esta conectando y mostrar la interfaz adecuada.
        if(ue.getTipo().equalsIgnoreCase("propietario")){

            ventana = "/com/example/PizzeriaGabriela/inicioPro.fxml";

        } else if (ue.getTipo().equalsIgnoreCase("cliente")) {

            ventana = "/com/example/PizzeriaGabriela/inicioCliente.fxml";

        }
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(ventana));
            Scene scene = new Scene(fxmlLoader.load(), 600, 400);
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("pizzeria la napolitana");
            stage.setScene(scene);
            stage.show();

    }

    public void irRegistro(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/registroClientes.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("La Pizzeria Napolitana");
        stage.setScene(scene);
        stage.show();

    }
}
