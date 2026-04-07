package Retos;

import java.util.Scanner;
import java.util.Random;

public class Tres {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(10) + 1;
        int intento = 0;
        int contador = 0;

        System.out.println("Adivina el número (del 1 al 10):");

        while (intento != numeroSecreto) {

            System.out.print("Ingresa tu número: ");
            intento = scanner.nextInt();
            contador++;

            if (intento < numeroSecreto) {
                System.out.println("El número es mayor");
            } else if (intento > numeroSecreto) {
                System.out.println("El número es menor");
            } else {
                System.out.println("¡Felicidades! Adivinaste en " + contador + " intentos");
            }
        }

        scanner.close();
    }
}