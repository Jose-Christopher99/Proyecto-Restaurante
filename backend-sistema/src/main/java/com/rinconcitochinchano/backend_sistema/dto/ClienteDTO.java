package com.rinconcitochinchano.backend_sistema.dto;

public class ClienteDTO extends PersonaDTO{
    private Integer idCliente;
    private String direccion;
    private String referencia;

    public ClienteDTO(){
        super ();
    }

    public ClienteDTO(String nroDoc, String tipoDoc, String nombre, String apellidoP, String apellidoM, String telefono, Integer idCliente, String direccion, String referencia) {
        super(nroDoc, tipoDoc, nombre, apellidoP, apellidoM, telefono);
        this.idCliente = idCliente;
        this.direccion = direccion;
        this.referencia = referencia;
    }

    public Integer getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Integer idCliente) {
        this.idCliente = idCliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }
}
