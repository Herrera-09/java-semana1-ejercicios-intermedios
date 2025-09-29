/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yanci_liseth_batres_herrera;

/**
 *
 * @author Mauricio
 */
import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
}

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Producto> inventario = new ArrayList<>();
        int opcion;

        do {
            System.out.println("\nSistema de Inventario");
            System.out.println("1. Registrar producto");
            System.out.println("2. Mostrar productos registrados");
            System.out.println("3. Calcular valor total del inventario");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Se limpiara el buffer

            switch (opcion) {
                case 1: // Registre un producto
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese el precio del producto: ");
                    double precio = scanner.nextDouble();
                    System.out.print("Ingrese la cantidad del producto: ");
                    int cantidad = scanner.nextInt();
                    inventario.add(new Producto(nombre, precio, cantidad));
                    System.out.println("Producto registrado exitosamente.");
                    break;

                case 2: // Se van a mostrar los productos registrados
                    System.out.println("Productos registrados:");
                    for (Producto producto : inventario) {
                        System.out.println("Nombre: " + producto.nombre + ", Precio: " + producto.precio + ", Cantidad: " + producto.cantidad);
                    }
                    break;

                case 3: 
                    double valorTotal = 0;
                    for (Producto producto : inventario) {
                        valorTotal += producto.precio * producto.cantidad;
                    }
                    System.out.println("Valor total del inventario: " + valorTotal);
                    break;

                case 4: 
                    System.out.println("Saliendo del sistema de inventario. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opcion no valida. Por favor intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }
}
