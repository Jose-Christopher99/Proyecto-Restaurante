package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;

@Entity
@Table(name="cliente")
public class Cliente extends Persona {
    /*@Id -> Indica que el atributo es llave primaria en nuestra base de datos.
    Va encima del atributo que definimos como llave primaria.
    * @Column -> Es una anotacion de JPA que se utiliza para mapear un atributo
    de la clase en Java a una columna especifica de una tabla en nuestra base de datos.
    name -> Indica el nombre de la columna en nuestra base de datos.
    nullable -> Puede ser false o true y este indica que esa columna o puede ser vacia o no.
    length -> Define la longitud maxima de nuestra columna si es definida como String o VARCHAR en SQL */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idCliente")
    private Integer idCliente;
    @Column(name="direccion", length = 50, nullable = true)
    private String direccion;
    @Column(name="referencia", length = 50, nullable = true)
    private String referencia;

    public Cliente (){
        super(null,null,null,null,null,null);
    }

    public Cliente(String nroDoc, String tipoDoc, String nombre, String apellidoP, String apellidoM, String telefono, String direccion, String referencia){
        super(nroDoc,tipoDoc, nombre, apellidoP, apellidoM, telefono);
        this.direccion= direccion;
        this.referencia= referencia;
    }

    public Cliente(Integer idCliente){
        super(null,null,null,null,null,null);
        this.idCliente=idCliente;
    }

    public Integer getIdCliente(){
        return idCliente;
    }

    public void setIdCliente(Integer idCliente){
        this.idCliente=idCliente;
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

    public String getNombreCompleto(){
        return this.getNombre() + " "+this.getApellidoP() +" "+ this.getApellidoM();
    }
}
