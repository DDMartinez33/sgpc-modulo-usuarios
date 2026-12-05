package com.sgpc.principal;

import com.sgpc.dao.UsuarioDAO;
import com.sgpc.modelo.Usuario;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Scanner;

/**
 * Menú por consola del módulo de gestión de usuarios del SGPC
 * (registro RF-E01 / RF-P07).
 */
public class Main {

    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1: registrarUsuario(); break;
                case 2: listarUsuarios(); break;
                case 3: buscarUsuario(); break;
                case 4: actualizarUsuario(); break;
                case 5: eliminarUsuario(); break;
                case 0: System.out.println("Hasta pronto."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== SGPC - Gestión de usuarios ===");
        System.out.println("1. Registrar usuario");
        System.out.println("2. Listar usuarios");
        System.out.println("3. Buscar usuario por id");
        System.out.println("4. Actualizar usuario");
        System.out.println("5. Eliminar usuario");
        System.out.println("0. Salir");
    }

    private static void registrarUsuario() {
        String documento = leerTexto("Documento: ");
        String nombres = leerTexto("Nombres: ");
        String apellidos = leerTexto("Apellidos: ");
        String correo = leerTexto("Correo: ");
        String telefono = leerTexto("Teléfono: ");
        String contrasena = generarHash(leerTexto("Contraseña: "));
        String rol = leerRol();
        int id = usuarioDAO.insertar(new Usuario(documento, nombres, apellidos, correo, telefono, contrasena, rol));
        System.out.println(id > 0 ? "Usuario registrado con id " + id : "No se pudo registrar el usuario.");
    }

    private static void listarUsuarios() {
        List<Usuario> usuarios = usuarioDAO.consultarTodos();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }
        usuarios.forEach(System.out::println);
    }

    private static void buscarUsuario() {
        Usuario usuario = usuarioDAO.consultarPorId(leerEntero("Id del usuario: "));
        System.out.println(usuario != null ? usuario : "Usuario no encontrado.");
    }

    private static void actualizarUsuario() {
        Usuario usuario = usuarioDAO.consultarPorId(leerEntero("Id del usuario a actualizar: "));
        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        usuario.setDocumento(leerTexto("Documento (" + usuario.getDocumento() + "): "));
        usuario.setNombres(leerTexto("Nombres (" + usuario.getNombres() + "): "));
        usuario.setApellidos(leerTexto("Apellidos (" + usuario.getApellidos() + "): "));
        usuario.setCorreo(leerTexto("Correo (" + usuario.getCorreo() + "): "));
        usuario.setTelefono(leerTexto("Teléfono (" + usuario.getTelefono() + "): "));
        usuario.setRol(leerRol());
        System.out.println(usuarioDAO.actualizar(usuario) ? "Usuario actualizado." : "No se pudo actualizar.");
    }

    private static void eliminarUsuario() {
        boolean eliminado = usuarioDAO.eliminar(leerEntero("Id del usuario a eliminar: "));
        System.out.println(eliminado ? "Usuario eliminado." : "No se pudo eliminar (¿existe el id?).");
    }

    private static String leerRol() {
        int opcion = leerEntero("Rol (1 = Enfermero, 2 = Paciente): ");
        return opcion == 1 ? "ENFERMERO" : "PACIENTE";
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return lector.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    /** Convierte la contraseña a SHA-256 para no guardarla en texto plano. */
    private static String generarHash(String texto) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(texto.getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : bytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 no disponible", e);
        }
    }
}
