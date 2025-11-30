package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;

@Entity
@Table(name="roles")
public class Roles {
    /*EL @GeneratedValue(strategy = GenerationType.IDENTITY) -> Indica que el valor del
      campo sera genreado automaticamente por la base de datos.
      GenerationType.IDENTITY -> Significa que se usara una columna auto-incremental
      (como AUTO_INCREMENT en MYSQL) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idRol")
    private Integer idRol;
    @Column(name="nombre", nullable = false, length = 13)
    private String nombreRol;
    @Column(name = "estado")
    private boolean estado;

    public Roles() {
        this.estado=true;
    }

    public Roles(Integer idRol, String nombre) {
        this.idRol = idRol;
        this.nombreRol = nombre;
        this.estado=true;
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

    public void setNombreRol(String nombre) {
        this.nombreRol = nombre;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
