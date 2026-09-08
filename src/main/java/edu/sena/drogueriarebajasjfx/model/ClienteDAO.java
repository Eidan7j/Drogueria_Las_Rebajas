package edu.sena.drogueriarebajasjfx.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // INSERTAR CLIENTE
    public void insertarCliente(Cliente c) {
        String sql = "INSERT INTO cliente (cedula, direccion, nombrePersona, targetaCliente) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getCedula());
            ps.setString(2, c.getDirreccion());
            ps.setString(3, c.getNombrePersona());
            ps.setString(4, c.getTargetaCliente());
            ps.executeUpdate();
            System.out.println("✅ Cliente insertado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar cliente: " + e.getMessage());
        }
    }


    // LISTAR CLIENTES
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Cliente c = new Cliente(
                        rs.getString("cedula"),
                        rs.getString("direccion"),
                        rs.getString("nombrePersona"),
                        rs.getString("targetaCliente")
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
        String sql = "UPDATE cliente SET direccion = ?, nombrePersona = ?, targetaCliente = ? WHERE cedula = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getDirreccion());
            ps.setString(2, c.getNombrePersona());
            ps.setString(3, c.getTargetaCliente());
            ps.setString(4, cedula);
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
        String sql = "DELETE FROM cliente WHERE cedula = ?";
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
