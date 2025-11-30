package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name="facturacion")
public class Facturacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idFacturacion")
    private Integer idFacturacion;
    @ManyToOne
    @JoinColumn(name="idOrden",nullable = false)
    private Ordenes ordenes;
    @Column(name="comprobante", nullable = false, length = 7)
    private String comprobante;
    @ManyToOne
    @JoinColumn(name="idCliente",nullable = false)
    private Cliente cliente;
    @Column(name="fechaEmision", nullable = false)
    private LocalDate fechaEmision;
    @Column(name="horaEmision", nullable = false)
    private LocalTime horaEmision;
    @Column(name="MontoTotal",nullable = false, precision = 6, scale = 2)
    private BigDecimal montoTotal;
    @ManyToOne
    @JoinColumn(name="idMetodo", nullable = false)
    private MetodoPago metodoPago;
    @Column(name="estadoPago")
    private String estadoPago;
    @Column(name = "estado")
    private boolean estado;

    public Facturacion() {
        this.estado=true;
    }

    public Facturacion(Integer idFacturacion, Ordenes ordenes, String comprobante, Cliente cliente, LocalDate fechaEmision, LocalTime horaEmision, BigDecimal montoTotal, MetodoPago metodoPago, String estadoPago) {
        this.idFacturacion = idFacturacion;
        this.ordenes = ordenes;
        this.comprobante = comprobante;
        this.cliente = cliente;
        this.fechaEmision = fechaEmision;
        this.horaEmision = horaEmision;
        this.montoTotal = montoTotal;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
        this.estado = true;
    }

    public Integer getIdFacturacion() {
        return idFacturacion;
    }

    public void setIdFacturacion(Integer idFacturacion) {
        this.idFacturacion = idFacturacion;
    }

    public Ordenes getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(Ordenes ordenes) {
        this.ordenes = ordenes;
    }

    public String getComprobante() {
        return comprobante;
    }

    public void setComprobante(String comprobante) {
        this.comprobante = comprobante;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public LocalTime getHoraEmision() {
        return horaEmision;
    }

    public void setHoraEmision(LocalTime horaEmision) {
        this.horaEmision = horaEmision;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}