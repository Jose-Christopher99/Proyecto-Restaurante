package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.MappedSuperclass;

/*@MappedSuperclass -> Indica que esta clase no es una entidad, pero todos
sus atributos seran heredados por sus clases hijas.*/
@MappedSuperclass
public abstract class Persona {
    private String nroDoc;
    private String tipoDoc;
    private String nombre;
    private String apellidoP;
    private String apellidoM;
    private String telefono;
    private boolean estado;

    public Persona() {
        this.estado=true;
    }

    public Persona(String nroDoc,String tipoDoc, String nombre, String apellidoP, String apellidoM, String telefono) {
        this.nroDoc=nroDoc;
        this.tipoDoc = tipoDoc;
        this.nombre = nombre;
        this.apellidoP = apellidoP;
        this.apellidoM = apellidoM;
        this.telefono = telefono;
        this.estado= true;
    }

    public String getNroDoc(){
        return nroDoc;
    }

    public void setNroDoc(String nroDoc){
        this.nroDoc=nroDoc;
    }

    public String getTipoDoc() {
        return tipoDoc;
    }

    public void setTipoDoc(String tipoDoc) {
        this.tipoDoc = tipoDoc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoP() {
        return apellidoP;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    public String getApellidoM() {
        return apellidoM;
    }

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
