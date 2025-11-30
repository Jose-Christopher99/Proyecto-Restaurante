package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;

@Entity
@Table(name="metodo_pago")
public class MetodoPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idMetodo")
    private Integer idMetodo;
    //TIPO DE PAGO TARJETA, EFECTIVO, YAPE, PLIN
    @Column(name = "tipoPago", nullable = false, length = 20)
    private String tipoPago;
    @Column(name = "estado")
    private boolean estado;

    public MetodoPago() {
        this.estado=true;
    }

    public MetodoPago(Integer idMetodo, String tipoPago) {
        this.idMetodo = idMetodo;
        this.tipoPago = tipoPago;
        this.estado = true;
    }

    public Integer getIdMetodo() {
        return idMetodo;
    }

    public void setIdMetodo(Integer idMetodo) {
        this.idMetodo = idMetodo;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(String tipoPago) {
        this.tipoPago = tipoPago;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
