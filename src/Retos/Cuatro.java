package Retos;

import java.util.Scanner;

public class Cuatro {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int edad;
        double ingresos;
        double primaBase;
        double aumento;
        double primaFinal;
        double porcentaje;

        System.out.print("Ingresa tu edad: ");
        edad = scanner.nextInt();

        System.out.print("Ingresa tus ingresos mensuales: ");
        ingresos = scanner.nextDouble();

        // Calcular prima base según la edad
        if (edad >= 70) {
            primaBase = 500;
        } else if (edad >= 50 && edad <= 69) {
            primaBase = 400;
        } else if (edad >= 30 && edad <= 49) {
            primaBase = 250;
        } else {
            primaBase = 100;
        }

        // Calcular aumento según ingresos
        if (ingresos >= 300) {
            porcentaje = 10;
            aumento = primaBase * 0.10;
        } else {
            porcentaje = 5;
            aumento = primaBase * 0.05;
        }

        // Calcular prima final
        primaFinal = primaBase + aumento;

        // Resultados
        System.out.println("Prima base: $" + primaBase);
        System.out.println("Porcentaje de aumento aplicado: " + porcentaje + "%");
        System.out.println("Monto aumentado: $" + aumento);
        System.out.println("Prima final mensual: $" + primaFinal);

        scanner.close();
    }
}