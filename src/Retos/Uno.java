package Retos;

import java.util.Scanner;
import java.util.Random;

public class Uno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingresa el número total de participantes: ");
        int participantes = scanner.nextInt();

        if (participantes > 0) {
            int ganador = random.nextInt(participantes) + 1;
            System.out.println("El número ganador es: " + ganador);
        } else {
            System.out.println("Debes ingresar un número mayor que 0.");
        }

        scanner.close();
    }
}