package com.sgpc.dao;

import com.sgpc.conexion.ConexionBD;
import com.sgpc.modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla usuario (operaciones CRUD con JDBC).
 * Usa PreparedStatement para evitar inyección SQL.
 */
public class UsuarioDAO {

    private static final String SQL_INSERTAR =
            "INSERT INTO usuario (documento, nombres, apellidos, correo, telefono, contrasena, rol, estado) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SQL_CONSULTAR_TODOS =
            "SELECT * FROM usuario ORDER BY id_usuario";
    private static final String SQL_CONSULTAR_POR_ID =
            "SELECT * FROM usuario WHERE id_usuario = ?";
    private static final String SQL_ACTUALIZAR =
            "UPDATE usuario SET documento = ?, nombres = ?, apellidos = ?, correo = ?, telefono = ?, rol = ?, estado = ? "
            + "WHERE id_usuario = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM usuario WHERE id_usuario = ?";

    /** Inserta un usuario y devuelve el id generado (o -1 si falla). */
    public int insertar(Usuario usuario) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            sentencia.setString(1, usuario.getDocumento());
            sentencia.setString(2, usuario.getNombres());
            sentencia.setString(3, usuario.getApellidos());
            sentencia.setString(4, usuario.getCorreo());
            sentencia.setString(5, usuario.getTelefono());
            sentencia.setString(6, usuario.getContrasena());
            sentencia.setString(7, usuario.getRol());
            sentencia.setBoolean(8, usuario.isEstado());
            sentencia.executeUpdate();
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    return claves.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
        }
        return -1;
    }

    /** Devuelve todos los usuarios registrados. */
    public List<Usuario> consultarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_TODOS);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                usuarios.add(mapearUsuario(resultado));
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    /** Busca un usuario por su id; devuelve null si no existe. */
    public Usuario consultarPorId(int idUsuario) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR_POR_ID)) {
            sentencia.setInt(1, idUsuario);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return mapearUsuario(resultado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar usuario: " + e.getMessage());
        }
        return null;
    }

    /** Actualiza los datos de un usuario (no cambia la contraseña). */
    public boolean actualizar(Usuario usuario) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {
            sentencia.setString(1, usuario.getDocumento());
            sentencia.setString(2, usuario.getNombres());
            sentencia.setString(3, usuario.getApellidos());
            sentencia.setString(4, usuario.getCorreo());
            sentencia.setString(5, usuario.getTelefono());
            sentencia.setString(6, usuario.getRol());
            sentencia.setBoolean(7, usuario.isEstado());
            sentencia.setInt(8, usuario.getIdUsuario());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }

    /** Elimina un usuario por su id. */
    public boolean eliminar(int idUsuario) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {
            sentencia.setInt(1, idUsuario);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    private Usuario mapearUsuario(ResultSet resultado) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(resultado.getInt("id_usuario"));
        usuario.setDocumento(resultado.getString("documento"));
        usuario.setNombres(resultado.getString("nombres"));
        usuario.setApellidos(resultado.getString("apellidos"));
        usuario.setCorreo(resultado.getString("correo"));
        usuario.setTelefono(resultado.getString("telefono"));
        usuario.setContrasena(resultado.getString("contrasena"));
        usuario.setRol(resultado.getString("rol"));
        usuario.setEstado(resultado.getBoolean("estado"));
        return usuario;
    }
}
