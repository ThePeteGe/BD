package dao;

import model.Rutina;
import util.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RutinaDAO {

    public void insertar(Rutina r) {
        String sql = "INSERT INTO rutina (nombre, descripcion, usuario_id, entrenador_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, r.getNombre());
            stmt.setString(2, r.getDescripcion());
            stmt.setInt(3, r.getUsuarioId());
            stmt.setInt(4, r.getEntrenadorId());
            stmt.executeUpdate();

            System.out.println(" Rutina insertada");

        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    public List<Rutina> listar() {
        List<Rutina> lista = new ArrayList<>();
        String sql = "SELECT * FROM rutina";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Rutina(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("usuario_id"),
                        rs.getInt("entrenador_id")
                ));
            }

        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
        return lista;
    }
}
