package com.jesus.control.modelo;

import java.util.List;
import java.util.ArrayList;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Proyecto {
    private long id;
    private String nombre;
    private Cliente cliente;
    private BigDecimal valor;
    private EstadoProyecto estado;
    private LocalDate fechaEntrega;
    private List<Pago> pagoList = new ArrayList<>();

    /*CUANTO ME DEBEN DE ESTE PROYECTO
    * pagoList: la lista donde se guardan todos los pagos del proyecto y utilizamos una ArraysList
    *
    * agregarPago: recibe un pago y lo mete en la lista, agrega ciertos valores que vayan abonando al proyecto
    * como lo hace en pagoList va agregando y lo mete en la variable pago que es la que aparece en el parentesis
    * getSaldoPendiente: calcula lo que me falta por cobrar.
    1. total empieza en cero
    2. el for recorre cada pago de la lista y suma su abono
    3. devuelve valor - total

 Con BigDecimal no se usa + ni -, se usa add y subtract,
 y hay que guardar el resultado:  total = total.add(...)

Ejemplo: cobro 500 mil, me pagan 200 mil y 100 mil -> me deben 200 mil*/

    public void agregarPago(Pago pago){
        pagoList.add(pago);
    }

    public BigDecimal getSaldoPendiente(){
        BigDecimal total = BigDecimal.ZERO;

        for (Pago pago: pagoList){
            total= total.add(pago.getAbono());
        }
        return valor.subtract(total);
    }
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
