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

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Calculadora Avanzada");
            System.out.println("Seleccione una operacion:");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. División");
            System.out.println("5. Potencia (x^y)");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Salir");
            System.out.print("Ingrese su opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1: // Suma
                    System.out.print("Ingrese el primer numero: ");
                    double suma1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double suma2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (suma1 + suma2));
                    break;

                case 2: // Resta
                    System.out.print("Ingrese el primer numero: ");
                    double resta1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double resta2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (resta1 - resta2));
                    break;

                case 3: // Multiplicación
                    System.out.print("Ingrese el primer numero: ");
                    double mult1 = scanner.nextDouble();
                    System.out.print("Ingrese el segundo numero: ");
                    double mult2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (mult1 * mult2));
                    break;

                case 4: // División
                    System.out.print("Ingrese el numerador: ");
                    double numerador = scanner.nextDouble();
                    System.out.print("Ingrese el divisor: ");
                    double divisor = scanner.nextDouble();
                    if (divisor == 0) {
                        System.out.println("Error: No se puede dividir entre 0.");
                    } else {
                        System.out.println("Resultado: " + (numerador / divisor));
                    }
                    break;

                case 5: // Potencia
                    System.out.print("Ingrese la base (x): ");
                    double base = scanner.nextDouble();
                    System.out.print("Ingrese el exponente (y): ");
                    double exponente = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.pow(base, exponente));
                    break;

                case 6: // Raíz cuadrada
                    System.out.print("Ingrese un numero: ");
                    double numero = scanner.nextDouble();
                    if (numero < 0) {
                        System.out.println("Error: No se puede calcular la raiz cuadrada de un numero negativo.");
                    } else {
                        System.out.println("Resultado: " + Math.sqrt(numero));
                    }
                    break;

                case 7: // Salir
                    System.out.println("Gracias por usar la Calculadora Avanzada. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Por favor intente de nuevo.");
            }
            System.out.println();
        } while (opcion != 7);

        scanner.close();
    }
}