package com.jesus.control.modelo;

import java.math.BigDecimal;

public class Main {
    public static void main (String[] args){

        Cliente cliente = new Cliente("324456", "jesus", "rios", "324354245", "jesusmanuelriosmejia@gmail.com", "ocaña" );
        Cliente cliente1 = new Cliente();

        Proyecto proyecto = new Proyecto();
        cliente1.setNombre("andres");


        System.out.println(cliente1.toString());
        System.out.println(cliente.toString());
    }
}
