package com.rinconcitochinchano.backend_sistema.dto;

public class MetodoPagoDTO {
    private Integer idMetodo;
    private String tipoPago;

    public MetodoPagoDTO() {}

    public MetodoPagoDTO(Integer idMetodo, String tipoPago) {
        this.idMetodo = idMetodo;
        this.tipoPago = tipoPago;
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
}
