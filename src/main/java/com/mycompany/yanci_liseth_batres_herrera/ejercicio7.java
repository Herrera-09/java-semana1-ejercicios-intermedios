/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.yanci_liseth_batres_herrera;

/**
 *
 * @author Mauricio
 */
import java.util.Random;
import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Random random = new Random();
        int numeroSecreto = random.nextInt(100) + 1; // Se va a genera un numero entre 1 y 100
        Scanner scanner = new Scanner(System.in);
        int intento;
        int contadorIntentos = 0;

        System.out.println("¡Bienvenidos/as al juego de adivinar el numero!");
        System.out.println("He generado un numero entre 1 y 100. ¡Intenta adivinarlo!");

        do {
            System.out.print("Ingrese su intento: ");
            intento = scanner.nextInt();
            contadorIntentos++;

            if (intento > numeroSecreto) {
                System.out.println("Demasiado alto.");
            } else if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo.");
            } else {
                System.out.println("¡Felicidades! Lo lograste en " + contadorIntentos + " intentos.");
            }
        } while (intento != numeroSecreto);

        scanner.close();
    }
}