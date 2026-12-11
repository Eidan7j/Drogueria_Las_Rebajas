package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import edu.sena.drogueriarebajasjfx.model.Devolucion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DevolucionDAO {

    public void insertarDevolucion(int idVenta, String motivo) {
        String sql = "INSERT INTO devolucion (idVenta, fecha, motivo) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (idVenta > 0) {
                ps.setInt(1, idVenta);
            } else {
                ps.setNull(1, Types.INTEGER);
            }
            ps.setDate(2, Date.valueOf(LocalDate.now()));
            ps.setString(3, motivo);
            ps.executeUpdate();
            System.out.println("✅ Devolución guardada en MySQL.");
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar devolución: " + e.getMessage());
        }
    }

    public List<Devolucion> listarDevoluciones() {
        List<Devolucion> lista = new ArrayList<>();
        String sql = "SELECT idDevolucion, idVenta, fecha, motivo FROM devolucion ORDER BY idDevolucion DESC";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Devolucion d = new Devolucion.Builder()
                        .fechaDevolucion(rs.getDate("fecha").toString())
                        .motivoDevolucion("Venta #" + rs.getInt("idVenta") + " - " + rs.getString("motivo"))
                        .productoDevolucion("Devolución #" + rs.getInt("idDevolucion"))
                        .build();
                lista.add(d);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar devoluciones: " + e.getMessage());
        }
        return lista;
    }
}