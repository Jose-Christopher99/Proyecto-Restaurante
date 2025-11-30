package com.rinconcitochinchano.backend_sistema.dto;

import java.math.BigDecimal;

public class ProductoDTO {
    private Integer idProducto;
    private String nombre;
    private Byte stock;
    private BigDecimal precioUni;
    private String imagen;
    private String descripcion;
    private int idCategoria;
    private String nombreCategoria;

    public ProductoDTO() {}

    public ProductoDTO(Integer id, String nombre, Byte stock, BigDecimal precioUni, String imagen, String descripcion, int idCategoria, String nombreCategoria) {
        this.idProducto = id;
        this.nombre = nombre;
        this.stock = stock;
        this.precioUni = precioUni;
        this.imagen = imagen;
        this.descripcion = descripcion;
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer id) {
        this.idProducto = id;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }
}
