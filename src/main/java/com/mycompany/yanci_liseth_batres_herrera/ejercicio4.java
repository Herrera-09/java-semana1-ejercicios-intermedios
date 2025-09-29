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

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de terminos de la serie Fibonacci que desea mostrar: ");
        int n = scanner.nextInt();

        mostrarFibonacci(n);

        scanner.close();
    }

    public static void mostrarFibonacci(int n) {
        if (n <= 0) {
            System.out.println("Por favor, ingrese un numero positivo.");
            return;
        }

        int a = 0, b = 1;
        System.out.print("Serie Fibonacci: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        System.out.println(); 
    }
}