package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import edu.sena.drogueriarebajasjfx.model.BaseDatosInterna.ConexionBD;
import edu.sena.drogueriarebajasjfx.model.TipoDePago;
import edu.sena.drogueriarebajasjfx.model.Venta;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public int insertarVenta(double total) {
        String sql = "INSERT INTO venta (fecha, total, idCliente, idUsuario, idCaja) VALUES (?, ?, NULL, 1, NULL)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setDouble(2, total);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    int idGenerado = keys.getInt(1);
                    System.out.println("✅ Venta #" + idGenerado + " guardada en MySQL.");
                    return idGenerado;
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar venta: " + e.getMessage());
        }
        return -1;
    }

    public List<Venta> listarVentas() {
        List<Venta> lista = new ArrayList<>();
        String sql = "SELECT idVenta, fecha, total FROM venta ORDER BY idVenta DESC";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Venta v = new Venta.Builder()
                        .numDeVenta(rs.getInt("idVenta"))
                        .fecha(rs.getDate("fecha").toString())
                        .valor(rs.getDouble("total"))
                        .tipoDePago(TipoDePago.EFECTIVO)
                        .build();
                lista.add(v);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar ventas: " + e.getMessage());
        }
        return lista;
    }
}