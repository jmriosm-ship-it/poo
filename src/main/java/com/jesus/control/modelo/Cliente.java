package com.jesus.control.modelo;

import java.time.LocalDate;
//se utiliza el import time cuando nos piden fecha o utilizamos la fecha

public class Cliente {

    private long id; //almacena numero grandes el long se usa para proyectos el integer igual
    private String nit;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correo;
    private String sitio;
    private LocalDate fechaRegistrada; // su definicion en variable seria LocalDate

    public Cliente() {
        this.fechaRegistrada= LocalDate.now();
    }

    public Cliente(String nit, String nombre, String apellido, String telefono, String correo, String sitio ) {
        this.nit = nit;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.correo = correo;
        this.sitio = sitio;
        this.fechaRegistrada= LocalDate.now();
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getSitio() {
        return sitio;
    }

    public void setSitio(String sitio) {
        this.sitio = sitio;
    }

    public LocalDate getFechaRegistrada() {
        return fechaRegistrada;
    }

    public long getId(){
        return id;
    }

    public void setId( long id){
        this.id= id ;
    }

    @Override
    public String toString() {
        return "Cliente{"+ "id="+ id  + ", nit='" + nit + '\'' + ", nombre='" + nombre + '\'' + ", apellido='" + apellido + '\'' + ", telefono='" + telefono + '\'' + ", correo='" + correo + '\'' + ", sitio='" + sitio + '\'' + ", fecha=" + fechaRegistrada + '}';
    }
}

