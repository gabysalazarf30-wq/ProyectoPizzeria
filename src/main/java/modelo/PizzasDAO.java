package modelo;

import entity.PizzasEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PizzasDAO {

    private ConexionBD conexionBD;

    public PizzasDAO(ConexionBD conexionBD) { this.conexionBD = conexionBD;}

    public int contarPizzasActivas() throws SQLException {

        String sql = "Select count(*) from pizzas where activa = true;";

        Connection con = conexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet resultado = ps.executeQuery();

        int totalPizzas = 0;

        if (resultado.next()){

            totalPizzas =  resultado.getInt(1);

        }
        resultado.close();
        ps.close();
        con.close();

        return totalPizzas;
    }

    public boolean desactivarPizza(int id) throws SQLException {

        String sql = "UPDATE pizzas SET activa = false WHERE id = ?";

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public ObservableList<PizzasEntity> listarPizzas() throws SQLException {

        ObservableList<PizzasEntity> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM pizzas WHERE activa = true";

            Connection con = conexionBD.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

                while (rs.next()) {

                    PizzasEntity pizza = new PizzasEntity();

                    pizza.setId(rs.getInt("id"));
                    pizza.setNombre(rs.getString("nombre"));
                    pizza.setPrecio(rs.getDouble("precio"));
                    pizza.setDescripcion(rs.getString("descripcion"));
                    pizza.setImagen(rs.getString("imagen"));
                    pizza.setImagen(rs.getString("imagen"));


                    lista.add(pizza);
                }

            return lista;
        }

    public boolean agregarPizza(PizzasEntity nuevaPizza) throws SQLException {

        String sql = "INSERT INTO pizzas(nombre, descripcion, precio, imagen, activa) VALUES (?,?,?,?,true);";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, nuevaPizza.getNombre());
        ps.setString(2, nuevaPizza.getDescripcion());
        ps.setDouble(3, nuevaPizza.getPrecio());
        ps.setString(4, nuevaPizza.getImagen());

        int res = ps.executeUpdate();

        ps.close();

        return res > 0;

    }

    public boolean modificarPizza(PizzasEntity modificarPizza) throws SQLException {

        String sql = "UPDATE pizzas SET nombre = ?, descripcion = ?, precio = ?, imagen = ? WHERE id = ?";

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.println("ID recibido: " + modificarPizza.getId());
            System.out.println("Nombre: " + modificarPizza.getNombre());

            ps.setString(1, modificarPizza.getNombre());
            ps.setString(2, modificarPizza.getDescripcion());
            ps.setDouble(3, modificarPizza.getPrecio());
            ps.setString(4, modificarPizza.getImagen());
            ps.setInt(5, modificarPizza.getId());

            int res = ps.executeUpdate();

            System.out.println("Filas modificadas: " + res);

            return res > 0;
        }
    }
}
