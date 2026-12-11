package edu.sena.drogueriarebajasjfx.model.BaseDatosInterna;

import edu.sena.drogueriarebajasjfx.model.Administrativo;
import edu.sena.drogueriarebajasjfx.model.Persona;
import edu.sena.drogueriarebajasjfx.model.Vendedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void insertarUsuario(String nombre, String usuario, String password, int idRol) {
        String sql = "INSERT INTO usuario (nombre, usuario, password, idRol) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, usuario);
            ps.setString(3, password);
            ps.setInt(4, idRol);
            ps.executeUpdate();
            System.out.println("✅ Usuario guardado en MySQL: " + nombre);
        } catch (SQLException e) {
            System.out.println("❌ Error al insertar usuario: " + e.getMessage());
        }
    }

    public boolean validarLogin(String usuario, String password) {
        String sql = "SELECT idUsuario FROM usuario WHERE usuario = ? AND password = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al validar login en MySQL: " + e.getMessage());
            return false;
        }
    }

    public List<Persona> listarUsuarios() {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT idUsuario, nombre, usuario, idRol FROM usuario";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String carnet = rs.getString("usuario");
                int idRol = rs.getInt("idRol");

                if (idRol == 1) {
                    lista.add(new Administrativo(carnet, "Base de Datos MySQL", nombre, 2500000, carnet));
                } else {
                    lista.add(new Vendedor(carnet, "Base de Datos MySQL", nombre, 1300000, carnet));
                }
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarUsuario(String carnetUsuario, String nuevoNombre) {
        String sql = "UPDATE usuario SET nombre = ? WHERE usuario = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nuevoNombre);
            ps.setString(2, carnetUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarUsuario(String carnetUsuario) {
        String sql = "DELETE FROM usuario WHERE usuario = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, carnetUsuario);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }
}