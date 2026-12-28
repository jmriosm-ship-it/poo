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

        Pago pago = new Pago(proyecto, new BigDecimal("200000"), LocalDate.of(27, 03,24), MetodoPago.TRANSFERENCIA );
        proyecto.setEstado(EstadoProyecto.DESARROLLO);

        //proyecto.setFechaEntrega(LocalDate.of(2027, 03, 24)); PARA PONER FECHA DE ENTREGA

        System.out.println(proyecto);

    }
}