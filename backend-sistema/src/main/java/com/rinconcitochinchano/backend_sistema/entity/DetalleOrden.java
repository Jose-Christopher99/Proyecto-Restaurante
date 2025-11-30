package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="detalle_orden")
public class DetalleOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idDetalle")
    private Integer idDetalle;
    @ManyToOne
    @JoinColumn(name="idOrden",nullable = false)
    private Ordenes ordenes;
    @ManyToOne
    @JoinColumn(name="idProducto",nullable = false)
    private Productos productos;
    @Column(name="cantidad", nullable = false)
    private Byte cantidad;
    @Column(name = "descuento", precision = 5, scale = 2, nullable = false)
    private BigDecimal descuento;
    @Column(name = "subtotal", precision = 5, scale = 2, nullable = false)
    private BigDecimal subtotal;
    @Column(name = "estadoOrden",length = 5, nullable = false)
    private String estadoOrden;
    @Column(name = "estado")
    private boolean estado;

    public DetalleOrden() {
        this.estado=true;
    }

    public DetalleOrden(Integer idDetalle, Ordenes ordenes, Productos productos, Byte cantidad, BigDecimal descuento, BigDecimal subtotal, String estadoOrden) {
        this.idDetalle = idDetalle;
        this.ordenes = ordenes;
        this.productos = productos;
        this.cantidad = cantidad;
        this.descuento = descuento;
        this.subtotal = subtotal;
        this.estadoOrden = estadoOrden;
        this.estado = true;
    }

    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Ordenes getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(Ordenes ordenes) {
        this.ordenes = ordenes;
    }

    public Productos getProductos() {
        return productos;
    }

    public void setProductos(Productos productos) {
        this.productos = productos;
    }

    public Byte getCantidad() {
        return cantidad;
    }

    public void setCantidad(Byte cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getDescuento() {
        return descuento;
    }

    public void setDescuento(BigDecimal descuento) {
        this.descuento = descuento;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public String getEstadoOrden() {
        return estadoOrden;
    }

    public void setEstadoOrden(String estadoOrden) {
        this.estadoOrden = estadoOrden;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
