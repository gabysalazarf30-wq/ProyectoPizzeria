package modelo;

import entity.UsuarioEntity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    private static ConexionBD conexionBD;

    public UsuarioDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    public static ObservableList<UsuarioEntity> buscarClientePorNombre(String nombre) throws SQLException {

        ObservableList<UsuarioEntity> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM usuarios WHERE nombre LIKE ?";

            Connection con = conexionBD.abrirConexion();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + nombre + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                UsuarioEntity clientes = new UsuarioEntity();

                clientes.setId(rs.getInt("id"));
                clientes.setNombre(rs.getString("nombre"));
                clientes.setUsuario(rs.getString("usuario"));
                clientes.setEmail(rs.getString("email"));
                clientes.setPassword(rs.getString("password"));
                clientes.setTipo(rs.getString("tipo"));
                clientes.setActivo(rs.getBoolean("activo"));

                lista.add(clientes);
            }

        return lista;
    }


    public UsuarioEntity consultarLogin(String user, String password) throws SQLException {

        String sql = "SELECT usuario, password, activo, tipo FROM usuarios WHERE usuario = ? AND password = ?";

        try (Connection con = conexionBD.abrirConexion();

             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    UsuarioEntity ue = new UsuarioEntity();

                    ue.setUsuario(rs.getString("usuario"));
                    ue.setPassword(rs.getString("password"));
                    ue.setActivo(rs.getBoolean("activo"));
                    ue.setTipo(rs.getString("tipo"));

                    return ue;
                }
            }
        }

        return null;
    }

    public boolean registrarCliente(UsuarioEntity nuevoUsuario) throws SQLException {

        String sql = "INSERT INTO usuarios(nombre, usuario, email, password, tipo, activo) VALUES (?,?,?,?,'Cliente',true);";

        Connection con = conexionBD.abrirConexion();

        PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nuevoUsuario.getNombre());
            ps.setString(2, nuevoUsuario.getUsuario());
            ps.setString(3, nuevoUsuario.getEmail());
            ps.setString(4, nuevoUsuario.getPassword());

            int res = ps.executeUpdate();

            ps.close();

            return res > 0;
    }

    public int contarClientes() throws SQLException {


        String sql = "Select count(*) from usuarios where activa = true and tipo = 'Cliente';";

        Connection con = conexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet resul = ps.executeQuery();

        int totalCliente = 0;

        if (resul.next()){

            totalCliente = resul.getInt(1);
        }
        resul.close();
        ps.close();
        con.close();


        return  totalCliente;
    }

    public boolean desactivarCliente(int id) throws SQLException {

        String sql = "UPDATE usuraios SET activa = false WHERE id = ?";

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    public ObservableList<UsuarioEntity> listarClientes() throws SQLException {

        ObservableList<UsuarioEntity> lista = FXCollections.observableArrayList();

        String sql = "SELECT * FROM usuarios WHERE activo = true";

        try (Connection con = conexionBD.abrirConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                UsuarioEntity clientes = new UsuarioEntity();

                clientes.setId(rs.getInt("id"));
                clientes.setNombre(rs.getString("nombre"));
                clientes.setUsuario(rs.getString("usuario"));
                clientes.setEmail(rs.getString("email"));
                clientes.setPassword(rs.getString("password"));
                clientes.setTipo(rs.getString("tipo"));
                clientes.setActivo(rs.getBoolean("activo"));

                lista.add(clientes);
            }
        }

        return lista;
    }
}