package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PedidosDAO {

    private ConexionBD conexionBD;

    public PedidosDAO(ConexionBD conexionBD) { this.conexionBD = conexionBD;}

    public int contarPedidos() throws SQLException {

        String sql = "Select count(*) from pedidos;";

        Connection con = conexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet resul = ps.executeQuery();

        int totalPedidos = 0;

        if (resul.next()){

            totalPedidos = resul.getInt(1);
        }
        resul.close();
        ps.close();
        con.close();


        return totalPedidos;
    }

    public double contarDinero() throws SQLException {

        String sql = "Select sum(importe) from pedidos;";

        Connection con = conexionBD.abrirConexion();
        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet resul = ps.executeQuery();

        double totalDinero = 0;

        if (resul.next()){

            totalDinero = resul.getDouble(1);
        }
        resul.close();
        ps.close();
        con.close();


        return  totalDinero;
    }
}
