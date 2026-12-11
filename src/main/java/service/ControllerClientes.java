package service;

import entity.UsuarioEntity;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import modelo.ConexionBD;
import modelo.UsuarioDAO;
import org.kordamp.ikonli.javafx.FontIcon;
import org.kordamp.ikonli.fontawesome5.FontAwesomeSolid;


import java.sql.SQLException;


public class ControllerClientes {

    @FXML
    public Label listadoClientes;
    @FXML
    public TextField buscarCliente;
    @FXML
    public TableView<UsuarioEntity> tablaClientes;
    @FXML
    public TableColumn<UsuarioEntity, String> nombre;
    @FXML
    public TableColumn<UsuarioEntity, String> usuario;
    @FXML
    public TableColumn<UsuarioEntity, String> email;
    @FXML
    public TableColumn<UsuarioEntity, Void> colAcciones;

    UsuarioDAO usuarioDAO;

    FontIcon icoClientes = new FontIcon(FontAwesomeSolid.USERS);
    FontIcon icoBusqueda = new FontIcon(FontAwesomeSolid.SEARCH);

    public void initialize() {

        usuarioDAO = new UsuarioDAO(new ConexionBD());

        icoClientes.setIconSize(18);
        icoClientes.setIconColor(Color.web("#800000"));

        icoBusqueda.setIconSize(22);
        icoBusqueda.setIconColor(Color.GRAY);

        listadoClientes.setGraphic(icoClientes);
        buscarCliente.setShape(icoBusqueda);

        nombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        usuario.setCellValueFactory(new PropertyValueFactory<>("usuario"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));

        cargarCliente();

        configurarColumnaAcciones();

    }
    private void cargarCliente() {

        try {
            tablaClientes.setItems(usuarioDAO.listarClientes());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void configurarColumnaAcciones() {

        colAcciones.setCellFactory(param -> new TableCell<UsuarioEntity, Void>() {


            private final Button btnBorrar = new Button("🗑");
            private final HBox contenedor = new HBox(10, btnBorrar);

            {
                btnBorrar.getStyleClass().add("btn-editar-borrar");


                btnBorrar.setOnAction(event -> {
                    UsuarioEntity cliente = getTableView().getItems().get(getIndex());
                    borrarPizza(cliente);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : contenedor);
            }
        });

    }

    private void borrarPizza(UsuarioEntity cliente) {

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Dar de baja Cliente");
        confirmacion.setHeaderText("¿Deseas desactivar a este cliente?");
        confirmacion.setContentText(cliente.getNombre());

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                usuarioDAO.desactivarCliente(cliente.getId());

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public void buscarClientes(ActionEvent actionEvent) throws SQLException {

           String busquedaCliente = buscarCliente.getText().trim();

           try {
               if(busquedaCliente.isEmpty()){
                   cargarCliente();

               }else {
                   tablaClientes.setItems(UsuarioDAO.buscarClientePorNombre(busquedaCliente));

               }
           }catch (SQLException e){
               e.printStackTrace();
           }

       }
}