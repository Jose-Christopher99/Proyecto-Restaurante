package com.rinconcitochinchano.backend_sistema.dto;

import java.math.BigDecimal;

public class DetalleFacturaDTO {
    private String nombreProducto;
    private Byte cantidad;
    private BigDecimal subtotal;
    private BigDecimal descuentoAplicado;

    public DetalleFacturaDTO() {
    }

    public DetalleFacturaDTO(String nombreProducto, Byte cantidad, BigDecimal subtotal, BigDecimal descuentoAplicado) {
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.descuentoAplicado = descuentoAplicado;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Byte getCantidad() {
        return cantidad;
    }

    public void setCantidad(Byte cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getDescuentoAplicado() {
        return descuentoAplicado;
    }

    public void setDescuentoAplicado(BigDecimal descuentoAplicado) {
        this.descuentoAplicado = descuentoAplicado;
    }
}
