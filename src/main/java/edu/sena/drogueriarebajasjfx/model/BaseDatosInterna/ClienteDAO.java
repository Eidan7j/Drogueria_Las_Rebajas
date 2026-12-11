package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import edu.sena.drogueriarebajasjfx.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // INSERTAR CLIENTE
    public boolean insertarCliente(Cliente c) {
        String sql = "INSERT INTO cliente (idCliente, nombre, telefono) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCedula());        // Guarda en idCliente
            ps.setString(2, c.getNombrePersona());  // Guarda en nombre
            ps.setString(3, c.getDirreccion());     // Guarda en telefono
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Cliente insertado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar cliente: " + e.getMessage());
        }
        return false;
    }

    // LISTAR CLIENTES
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT idCliente, nombre, telefono FROM cliente";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getString("idCliente"),
                        rs.getString("telefono"),
                        rs.getString("nombre"),
                        "N/A"
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // ACTUALIZAR CLIENTE
    public boolean actualizarCliente(String cedula, Cliente c) {
        String sql = "UPDATE cliente SET nombre = ?, telefono = ? WHERE idCliente = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombrePersona());
            ps.setString(2, c.getDirreccion());
            ps.setString(3, cedula);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("✅ Cliente actualizado correctamente.");
                return true;
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar cliente: " + e.getMessage());
        }
        return false;
    }

    // ELIMINAR CLIENTE
    public boolean eliminarCliente(String cedula) {
        String sql = "DELETE FROM cliente WHERE idCliente = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cedula);
            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar cliente: " + e.getMessage());
        }
        return false;
    }
}