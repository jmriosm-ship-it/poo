package com.jesus.control.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Pago {
    private long id;
    private Proyecto proyecto;
    private BigDecimal abono;
    private LocalDate fechaAbono;
    private MetodoPago metodoPago;

    public Pago(){
    }

    public Pago(Proyecto proyecto, BigDecimal abono, LocalDate fechaAbono, MetodoPago metodoPago) {
        this.proyecto = proyecto;
        this.abono = abono;
        this.fechaAbono = fechaAbono;
        this.metodoPago = metodoPago;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Proyecto getProyecto() {
        return proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public BigDecimal getAbono() {
        return abono;
    }

    public void setAbono(BigDecimal abono) {
        this.abono = abono;
    }

    public LocalDate getFechaAbono() {
        return fechaAbono;
    }

    public void setFechaAbono(LocalDate fechaAbono) {
        this.fechaAbono = fechaAbono;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    @Override
    public String toString() {
        return "Pago{" +
                "id=" + id +
                ", proyecto=" + proyecto +
                ", abono=" + abono +
                ", fechaAbono=" + fechaAbono +
                ", metodoPago=" + metodoPago +
                '}';
    }
}
