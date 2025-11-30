package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="productos")
public class Productos {
    /*precision -> Define el numero total de dígitos que puede tener el número (antes y después del punto decimal).
    scale -> Define el numero de dígitos después del punto decimal.*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idProducto")
    private Integer idProducto;
    @Column(name="nombre", nullable = false, length = 50)
    private String nombre;
    @Column(name="stock")
    private Byte stock;
    @Column(name="precioUni", nullable = false, precision = 5, scale = 2)
    private BigDecimal precioUni;
    @Column(name="imagen", length = 255)
    private String imagen;
    @ManyToOne
    @JoinColumn(name="idCategoria",nullable = false)
    private Categorias categorias;
    @Column(name="descripcion")
    private String descripcion;
    @Column(name = "estado")
    private boolean estado;
    /*@Transient
    private Integer idCategoria;*/

    public Productos(){
        this.estado=true;
    }
    public Productos(String nombre, Byte stock, BigDecimal precioUni, String imagen, Categorias categorias, String descripcion) {
        this.nombre = nombre;
        this.stock = stock;
        this.precioUni = precioUni;
        this.imagen = imagen;
        this.categorias = categorias;
        this.descripcion= descripcion;
        this.estado = true;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Byte getStock() {
        return stock;
    }

    public void setStock(Byte stock) {
        this.stock = stock;
    }

    public BigDecimal getPrecioUni() {
        return precioUni;
    }

    public void setPrecioUni(BigDecimal precioUni) {
        this.precioUni = precioUni;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public Categorias getCategorias() {
        return categorias;
    }

    public void setCategorias(Categorias categorias) {
        this.categorias = categorias;
    }

    public boolean getEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    //public Integer getIdCategoria(){ return idCategoria;}

    //public void setIdCategoria(Integer  idCategoria) {this.idCategoria= idCategoria;}

    public String getDescripcion(){ return descripcion;}

    public void setDescripcion(String descripcion){this.descripcion= descripcion;}
}
