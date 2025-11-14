package dao;

import model.Entrenador;
import util.MySQLConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntrenadorDAO {

    public void insertar(Entrenador e) {
        String sql = "INSERT INTO entrenador (nombre, especialidad) VALUES (?, ?)";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, e.getNombre());
            stmt.setString(2, e.getEspecialidad());
            stmt.executeUpdate();

            System.out.println("✔ Entrenador insertado");

        } catch (Exception ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
    }

    public List<Entrenador> listar() {
        List<Entrenador> lista = new ArrayList<>();
        String sql = "SELECT * FROM entrenador";

        try (Connection conn = MySQLConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                lista.add(new Entrenador(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("especialidad")
                ));
            }

        } catch (Exception ex) {
            System.out.println("❌ Error: " + ex.getMessage());
        }
        return lista;
    }
}
