package com.rinconcitochinchano.backend_sistema.dto;

public class RolesDTO {
    private Integer idRol;
    private String nombreRol;

    public RolesDTO() {}

    public RolesDTO(Integer idRol, String nombre) {
        this.idRol = idRol;
        this.nombreRol = nombre;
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
