package dao;

import conexion.Conexion;
import modelo.Gasto;

import java.sql.*;

public class GastoDAO {

    public void insertar(Gasto gasto) {
        String sql = "INSERT INTO gastos(descripcion, valor, fecha) VALUES (?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, gasto.getDescripcion());
            ps.setDouble(2, gasto.getValor());
            ps.setDate(3, new java.sql.Date(gasto.getFecha().getTime()));

            ps.executeUpdate();
            System.out.println("Gasto guardado");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void listar() {
        String sql = "SELECT * FROM gastos";
        try (Connection con = Conexion.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " - " +
                    rs.getString("descripcion") + " - " +
                    rs.getDouble("valor")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void actualizar(int id, String descripcion, double valor) {
        String sql = "UPDATE gastos SET descripcion=?, valor=? WHERE id=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, descripcion);
            ps.setDouble(2, valor);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Gasto actualizado");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM gastos WHERE id=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Gasto eliminado");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}