/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.multimodal;

import java.util.Scanner;

/**
 *
 * @author luisi
 */
public class Cliente {
    private String tipoDocumento;
    private int documento;
    private String nombre;
    private int edad = 0;
    private String ciudadSalida;
    private String ciudadDestino;
    private int duracionViaje;
    private double costoViaje = 0;
    private int tipoVehiculo;
    private double total;
    boolean tienePermiso = false; //no tiene permiso para viajar
    
    Scanner sc = new Scanner(System.in);
    
    public void InfoCliente(){
        System.out.println("Ingrese su edad: ");
        edad = sc.nextInt();
        if(edad < 18 && !tienePermiso){
            System.out.println("No tienes permiso, no puede viajar siendo menor de edad..");
            System.exit(0);//se bloquea y termina la ejecucion del codigo
        }
        System.out.println("Continuando con el proceso del viaje");
        sc.nextLine();
        System.out.println("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.println("Ingrese su tipo de documento: ");
        tipoDocumento = sc.nextLine();
        System.out.println("Ingrese su numero de documento: ");
        documento = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese lugar de salida : ");
        ciudadSalida = sc.nextLine();
        System.out.println("Ingrese su lugar de destino: ");
        ciudadDestino = sc.nextLine();
        System.out.println("Duracion del viaje en horas: ");
        duracionViaje = sc.nextInt();
        System.out.println("Costo del viaje:$ ");
        costoViaje = sc.nextDouble();
        System.out.println("Escoja tipo de vehiculo "
                + "(1- Bus, 2- MiniBus, 3- Coche): ");
        tipoVehiculo = sc.nextInt();
    }
      
    public void verInfo(){
        System.out.println("----------FACTURA ELECTRONICA------");
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo de documento: " + tipoDocumento);
        System.out.println("Documento: " + documento);
        System.out.println("Edad: " + edad);
        System.out.println("Salida: " + ciudadSalida);
        System.out.println("Destino: " + ciudadDestino);
        System.out.println("Duracion del viaje: " + duracionViaje + " horas");
        if(tipoVehiculo == 1){
            total = costoViaje;
            System.out.println("El Bus no tienes recargo..");
        }else if(tipoVehiculo == 2){
            total = costoViaje * 10;
            System.out.println("El MiniBus tiene recargo del 10%..");
        }else if(tipoVehiculo == 3){
            total = costoViaje * 15;
            System.out.println("EL Coche tiene recargo del 15%..");
        }else{
            System.out.println("¡¡¡Error!!!!");
        }
        
        System.out.println("Total:$ " + total);
    }
}
