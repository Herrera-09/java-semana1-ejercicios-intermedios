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

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese un numero para calcular su factorial: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("El factorial no esta definido para numeros negativos.");
        } else {
            long factorial = calcularFactorial(n);
            System.out.println("El factorial de " + n + " es: " + factorial);
        }

        scanner.close();
    }

    public static long calcularFactorial(int n) {
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i; // Se multiplica el resultado por i en cada iteracion
        }
        return resultado;
    }
}