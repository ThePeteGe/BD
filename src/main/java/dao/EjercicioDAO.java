package dao;

import model.Ejercicio;
import util.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EjercicioDAO {

    public void insertar(Ejercicio e) {
        String sql = "INSERT INTO ejercicio (nombre, series, repeticiones, rutina_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNombre());
            stmt.setInt(2, e.getSeries());
            stmt.setInt(3, e.getRepeticiones());
            stmt.setInt(4, e.getRutinaId());
            stmt.executeUpdate();

            System.out.println(" Ejercicio insertado");

        } catch (Exception ex) {
            System.out.println(" Error: " + ex.getMessage());
        }
    }

    public List<Ejercicio> listar() {
        List<Ejercicio> lista = new ArrayList<>();
        String sql = "SELECT * FROM ejercicio";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Ejercicio(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("series"),
                        rs.getInt("repeticiones"),
                        rs.getInt("rutina_id")
                ));
            }

        } catch (Exception ex) {
            System.out.println(" Error: " + ex.getMessage());
        }
        return lista;
    }
}
