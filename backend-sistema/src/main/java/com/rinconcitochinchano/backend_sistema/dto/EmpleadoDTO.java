package com.rinconcitochinchano.backend_sistema.dto;

public class EmpleadoDTO extends PersonaDTO{
    private Integer idEmpleado;
    private String usuario;
    private String contrasena;
    private Integer idRol;
    private String nombreRol;

    public EmpleadoDTO() {
        super();
    }

    public EmpleadoDTO(String nroDoc, String tipoDoc, String nombre, String apellidoP, String apellidoM, String telefono, Integer idEmpleado, String usuario, String contrasena, Integer idRol, String nombre1) {
        super(nroDoc, tipoDoc, nombre, apellidoP, apellidoM, telefono);
        this.idEmpleado = idEmpleado;
        this.usuario = usuario;
        //this.contrasena = contrasena;
        this.idRol = idRol;
        this.nombreRol = nombre1;
    }

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /*public String getContrasena() {
        return contrasena;
    }*/

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Integer getIdRol() {
        return idRol;
    }

    public void setIdRol(Integer idRol) {
        this.idRol = idRol;
    }

    public String getNombreRol() {
        return nombreRol;
    }

    public void setNombreRol(String nombreRol) {
        this.nombreRol = nombreRol;
    }
}
