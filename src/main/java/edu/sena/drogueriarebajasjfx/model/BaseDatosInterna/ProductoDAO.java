package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import edu.sena.drogueriarebajasjfx.model.Producto;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public void insertarProducto(Producto p) {
        String sql = "INSERT INTO producto (numSerie, nombreProducto, precio, fechaVencimiento) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNumSerie());
            ps.setString(2, p.getNombreProducto());
            ps.setDouble(3, p.getPrecio());
            if (p.getFechaVencimiento() != null) {
                ps.setDate(4, Date.valueOf(p.getFechaVencimiento().toLocalDate()));
            } else {
                ps.setNull(4, Types.DATE);
            }
            ps.executeUpdate();
            System.out.println("✅ Producto guardado en MySQL: " + p.getNombreProducto());
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar producto: " + e.getMessage());
        }
    }

    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT numSerie, nombreProducto, precio, fechaVencimiento FROM producto";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Date fechaSql = rs.getDate("fechaVencimiento");
                LocalDateTime fechaVenc = (fechaSql != null)
                        ? fechaSql.toLocalDate().atStartOfDay()
                        : LocalDateTime.now().plusYears(1);

                lista.add(new Producto(
                        rs.getString("numSerie"),
                        rs.getString("nombreProducto"),
                        rs.getDouble("precio"),
                        fechaVenc
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    public Producto buscarProducto(String numSerie) {
        String sql = "SELECT numSerie, nombreProducto, precio, fechaVencimiento FROM producto WHERE numSerie = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numSerie);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Date fechaSql = rs.getDate("fechaVencimiento");
                    LocalDateTime fechaVenc = (fechaSql != null)
                            ? fechaSql.toLocalDate().atStartOfDay()
                            : LocalDateTime.now().plusYears(1);

                    return new Producto(
                            rs.getString("numSerie"),
                            rs.getString("nombreProducto"),
                            rs.getDouble("precio"),
                            fechaVenc
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al buscar producto: " + e.getMessage());
        }
        return null;
    }

    public boolean actualizarProducto(String numSerie, Producto p) {
        String sql = "UPDATE producto SET nombreProducto = ?, precio = ?, fechaVencimiento = ? WHERE numSerie = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombreProducto());
            ps.setDouble(2, p.getPrecio());
            if (p.getFechaVencimiento() != null) {
                ps.setDate(3, Date.valueOf(p.getFechaVencimiento().toLocalDate()));
            } else {
                ps.setNull(3, Types.DATE);
            }
            ps.setString(4, numSerie);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarProducto(String numSerie) {
        String sql = "DELETE FROM producto WHERE numSerie = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, numSerie);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
}