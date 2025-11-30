package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;

@Entity
@Table(name="mesas")
public class Mesas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idMesa")
    private Integer idMesa;
    @Column(name="numero", unique = true, nullable = false)
    private Byte numero;
    //DISPONIBLE, OCUPADO, RESERVADO
    @Column(name = "disponibilidad", length = 10)
    private String disponibilidad;
    @Column(name = "estado")
    private boolean estado;

    public Mesas() {
        this.disponibilidad="Disponible";
        this.estado=true;
    }

    public Mesas(Integer idMesa, Byte numero) {
        this.idMesa = idMesa;
        this.numero = numero;
        this.disponibilidad = "Disponible";
        this.estado=true;
    }

    public Integer getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(Integer idMesa) {
        this.idMesa = idMesa;
    }

    public Byte getNumero() {
        return numero;
    }

    public void setNumero(Byte numero) {
        this.numero = numero;
    }

    public String getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(String disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
