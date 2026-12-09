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

public class ControllerRegistroClientes {

    @FXML
    public TextField nomApe;
    @FXML
    public TextField usuario;
    @FXML
    public TextField email;
    @FXML
    public PasswordField contrasena;
    @FXML
    public PasswordField confiContra;

    Alert alert = new Alert(Alert.AlertType.INFORMATION);

    UsuarioDAO usuarioDAO;

    @FXML
    public void initialize() {
        usuarioDAO = new UsuarioDAO(new ConexionBD());
    }

    public void registrarClientes(ActionEvent actionEvent) throws SQLException {

        String nombreApe = nomApe.getText().trim();
        String user = usuario.getText().trim();
        String correo = email.getText().trim();
        String contra = contrasena.getText().trim();
        
        
        if(nombreApe.isEmpty()){
            
            alert.setContentText("El campo de nombre y apellido no puede estar Vacio");
            alert.showAndWait();
            return;
            
        } else if (user.isEmpty()) {

            alert.setContentText("El campo de usuario no puede estar Vacio");
            alert.showAndWait();
            return;
            
        } else if (correo.isEmpty()) {

            alert.setContentText("El campo de correo no puede estar Vacio");
            alert.showAndWait();
            return;
            
        } else if (!correo.contains("@") && correo.contains(".")) {

            alert.setContentText("El campo de correo debe de tener el formato adecuado.");
            alert.showAndWait();
            return;
            
        } else if (contra.isEmpty()) {

            alert.setContentText("El campo de contraseña no puede estar Vacio");
            alert.showAndWait();
            return;

        }
        if (!contra.equalsIgnoreCase(confiContra.getText().trim())){

            alert.setContentText("la contraseña no coincide");
            alert.showAndWait();
            return;
        }

        UsuarioEntity nuevoUsuario = new UsuarioEntity(0, nombreApe, user, correo, contra, "Cliente", true);

        boolean esValidoUser = usuarioDAO.registrarCliente(nuevoUsuario);

        if (esValidoUser){

            alert.setContentText("Cliente registrado");
            alert.showAndWait();
        }else {

            alert.setContentText("Error no se pudo registrar al Cliente");
            alert.showAndWait();
        }

    }
    public void volverLogin(ActionEvent actionEvent) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/PizzeriaGabriela/inicioSesion.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage stage = (Stage)((Node)(actionEvent.getSource())).getScene().getWindow();

        stage.setTitle("Registro de Programadores ");
        stage.setScene(scene);
        stage.show();
    }


}
