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

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de estudiantes: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("La cantidad de estudiantes debe ser un numero positivo.");
        } else {
            double[] notas = new double[n];
            double suma = 0;
            double notaMaxima = Double.NEGATIVE_INFINITY; // Se inicializa en el menor valor posible
            double notaMinima = Double.POSITIVE_INFINITY; // Se inicializa en el mayor valor posible

            // Este es para el ingreso de notas
            for (int i = 0; i < n; i++) {
                System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
                notas[i] = scanner.nextDouble();
                suma += notas[i];

                // Esto es para actualizar la nota mas alta y la mas baja
                if (notas[i] > notaMaxima) {
                    notaMaxima = notas[i];
                }
                if (notas[i] < notaMinima) {
                    notaMinima = notas[i];
                }
            }

            double promedio = suma / n; // Con esto podemos calcular el promedio

            // Aqui se mostraran los resultados
            System.out.println("Promedio general: " + promedio);
            System.out.println("Nota mas alta: " + notaMaxima);
            System.out.println("Nota mas baja: " + notaMinima);
        }

        scanner.close();
    }
}