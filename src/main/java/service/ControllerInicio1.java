package service;

import entity.PedidosEntity;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import modelo.ConexionBD;
import modelo.PedidosDAO;
import modelo.PizzasDAO;
import modelo.UsuarioDAO;

import java.sql.SQLException;

public class ControllerInicio1 {

    @FXML
    public Label pizzas, clientes, pedidos, dinero;

    PedidosDAO pedidosDAO;
    PizzasDAO pizzasDAO;
    UsuarioDAO usuarioDAO;

    @FXML
    public void initialize() throws SQLException {

        ConexionBD conexionBD = new ConexionBD();
        pedidosDAO = new PedidosDAO(conexionBD);
        pizzasDAO = new PizzasDAO(conexionBD);
        usuarioDAO = new UsuarioDAO(conexionBD);


        pizzas.setText(String.valueOf(pizzasDAO.contarPizzasActivas()));
        clientes.setText(String.valueOf(usuarioDAO.contarClientes()));
        pedidos.setText(String.valueOf(pedidosDAO.contarPedidos()));
        dinero.setText(pedidosDAO.contarDinero() + "€" );

    }


}
