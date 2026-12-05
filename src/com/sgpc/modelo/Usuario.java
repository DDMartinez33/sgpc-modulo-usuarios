package com.sgpc.modelo;

/**
 * Clase de dominio que representa a un usuario del SGPC
 * (puede tener el rol de enfermero o de paciente).
 */
public class Usuario {

    private int idUsuario;
    private String documento;
    private String nombres;
    private String apellidos;
    private String correo;
    private String telefono;
    private String contrasena;
    private String rol;      // ENFERMERO | PACIENTE
    private boolean estado;

    public Usuario() {
    }

    public Usuario(String documento, String nombres, String apellidos, String correo,
                   String telefono, String contrasena, String rol) {
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.rol = rol;
        this.estado = true;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }

    @Override
    public String toString() {
        return idUsuario + " | " + documento + " | " + nombres + " " + apellidos
                + " | " + correo + " | " + telefono + " | " + rol
                + " | " + (estado ? "Activo" : "Inactivo");
    }
}
