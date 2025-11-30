package com.rinconcitochinchano.backend_sistema.entity;

import jakarta.persistence.*;
import java.util.Random;

@Entity
@Table(name="empleados")
public class Empleados extends Persona{
    //unique= true -> Indica que los valores ingresados en la columna debe ser unico (no repetido)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idEmpleado")
    private Integer idEmpleado;
    @Column(name="usuario", unique = true, nullable = false, length = 10)
    private String usuario;
    @Column(name="contraseña", nullable = false, length = 255)
    private String contrasena;
    @ManyToOne
    @JoinColumn(name = "idRol", nullable = false)
    private Roles roles;
    //@Transient
    //private Integer idRol;

    public Empleados(String nroDoc, String tipoDoc, String nombre, String apellidoP, String apellidoM, String telefono, String usuario, String contrasena, Roles roles) {
        super(nroDoc,tipoDoc, nombre, apellidoP, apellidoM, telefono);
        this.usuario= usuario;
        this.contrasena= contrasena;
        this.roles=roles;
    }
    public Empleados(Integer idEmpleado){
        super(null,null,null,null,null,null);
        this.idEmpleado=idEmpleado;
    }
    public Empleados () {
        super(null,null,null,null,null,null);
    }

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Roles getRoles() {
        return roles;
    }

    public void setRoles(Roles roles) {
        this.roles = roles;
    }

    //Metodo para generar usuario automaticamente
    public void generarUsuario(){
        Random r= new Random();
        int nro= r.nextInt(1000);
        if(roles !=null && roles.getIdRol() != 0){
            switch (roles.getIdRol()){
                case 1 -> usuario= "ADMI"+nro;
                case 2 -> usuario= "MES"+nro;
                case 3 -> usuario= "COC"+nro;
            }
        }
    }
    //Metodo para generar contraseñas automaticamente
    public void generarContrasena(){
        Random r= new Random();
        contrasena= getNombre().substring(0,3)+getApellidoP().substring(0,3)+"@"+r.nextInt(1000);
    }
}
