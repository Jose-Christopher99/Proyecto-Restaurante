package com.rinconcitochinchano.backend_sistema.dto;

public class MesaDTO {
    private Integer idMesa;
    private Byte numero;
    private String disponibilidad;

    public MesaDTO() {
        this.disponibilidad="Disponible";
    }

    public MesaDTO(Integer idMesa, Byte numero) {
        this.idMesa = idMesa;
        this.numero = numero;
        this.disponibilidad = "disponible";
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
}
