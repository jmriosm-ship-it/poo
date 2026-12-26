package com.jesus.control.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
public class Proyecto {
    private long id;
    private String nombre;
    private Cliente cliente;
    private BigDecimal valor;
    private EstadoProyecto estado;
    private LocalDate fechaEntrega;

    public Proyecto(){
    }

    public Proyecto(String nombre, Cliente cliente, BigDecimal valor, EstadoProyecto estado, LocalDate fechaEntrega) {
        this.nombre = nombre;
        this.cliente = cliente;
        this.valor = valor;
        this.estado = estado;
        this.fechaEntrega = fechaEntrega;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public EstadoProyecto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProyecto estado) {
        this.estado = estado;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    @Override
    public String toString() {
        return "Proyecto{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", cliente='" + cliente + '\'' +
                ", valor=" + valor +
                ", estado=" + estado +
                ", fechaEntrega=" + fechaEntrega +
                '}';
    }
}
