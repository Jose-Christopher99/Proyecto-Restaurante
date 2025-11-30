package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name="orden")
public class Ordenes {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idOrden")
    private Integer idOrden;
    @ManyToOne
    @JoinColumn(name="idMesa",nullable = false)
    private Mesas mesas;
    @ManyToOne
    @JoinColumn(name = "idEmpleado",nullable = false)
    private Empleados empleados;
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
    @Column(name = "hora", nullable = false)
    private LocalTime hora;
    @OneToMany(mappedBy = "ordenes", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DetalleOrden> detallesOrden;
    @Column(name = "estado")
    private boolean estado;

    public Ordenes(Mesas mesas, Empleados empleados, LocalDate fecha, LocalTime hora){
        this.mesas= mesas;
        this.empleados= empleados;
        this.fecha=fecha;
        this.hora= hora;
        this.estado=true;
    }
    public Ordenes (){
        this.estado=true;
    }

    public Integer getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(Integer idOrden) {
        this.idOrden = idOrden;
    }

    public Mesas getMesas() {
        return mesas;
    }

    public void setMesas(Mesas mesas) {
        this.mesas = mesas;
    }

    public Empleados getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleados empleados) {
        this.empleados = empleados;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    public List<DetalleOrden> getDetallesOrden() {
        return detallesOrden;
    }

    public void setDetallesOrden(List<DetalleOrden> detallesOrden) {
        this.detallesOrden = detallesOrden;
    }
}
