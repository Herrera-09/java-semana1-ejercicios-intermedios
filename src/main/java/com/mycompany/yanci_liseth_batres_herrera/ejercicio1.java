/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yanci_liseth_batres_herrera;

/**
 *
 * @author Mauricio
 */
import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        double saldo = 0.0;
        int opcion;

        do {
            System.out.println("Bienvenidos/as al Cajero Automático");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo actual es: $" + saldo);
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a depositar: ");
                    double deposito = scanner.nextDouble();
                    saldo += deposito;
                    System.out.println("Deposito exitoso. Su nuevo saldo es: $" + saldo);
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a retirar: ");
                    double retiro = scanner.nextDouble();
                    if (retiro > saldo) {
                        System.out.println("Error: No puede retirar mas del saldo disponible.");
                    } else {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso. Su nuevo saldo es: $" + saldo);
                    }
                    break;
                case 4:
                    System.out.println("Gracias por usar el Cajero Automatico. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion no valida. Por favor intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 4);

        scanner.close();
    }
}