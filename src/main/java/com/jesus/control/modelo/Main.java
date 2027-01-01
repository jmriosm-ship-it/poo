package com.jesus.control.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("324456", "jesus", "rios", "324354245", "jesusmanuelriosmejia@gmail.com", "ocaña");
        Cliente cliente1 = new Cliente();

        Proyecto proyecto = new Proyecto();
        cliente1.setNombre("andres");

        proyecto.setNombre("quality shop");
        proyecto.setCliente(cliente);
        proyecto.setValor(new BigDecimal(500000));

        Pago pago = new Pago(proyecto, new BigDecimal("200000"), LocalDate.of(2027, 03,24), MetodoPago.TRANSFERENCIA );

        proyecto.agregarPago(pago);

        Pago pago2 = new Pago(proyecto, new BigDecimal("100000"), LocalDate.of(2026, 04,27),MetodoPago.EFECTIVO);
        proyecto.agregarPago(pago2);

        proyecto.setEstado(EstadoProyecto.ENTREGADO);

        //proyecto.setFechaEntrega(LocalDate.of(2027, 03, 24)); PARA PONER FECHA DE ENTREGA

        System.out.println(proyecto);
        System.out.println("Me deben: " + proyecto.getSaldoPendiente());

    }
}