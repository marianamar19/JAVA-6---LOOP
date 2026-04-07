package Retos;

import java.util.Scanner;

public class Cinco {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String usuario;
        String contrasena;
        int opcion;
        double saldo = 1000.0; // saldo inicial de ejemplo

        // Inicio de sesión
        System.out.print("Ingresa tu nombre de usuario: ");
        usuario = scanner.nextLine();

        System.out.print("Ingresa tu contraseña: ");
        contrasena = scanner.nextLine();

        System.out.println("\nBienvenido(a), " + usuario);

        do {
            System.out.println("\nMENÚ");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Consultar últimos movimientos");
            System.out.println("5. Convertir divisas");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Tu saldo actual es: $" + saldo);
                    break;

                case 2:
                    System.out.print("Ingresa la cantidad a depositar: ");
                    double deposito = scanner.nextDouble();

                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Depósito realizado con éxito.");
                        System.out.println("Nuevo saldo: $" + saldo);
                    } else {
                        System.out.println("Cantidad no válida.");
                    }
                    break;

                case 3:
                    System.out.print("Ingresa la cantidad a retirar: ");
                    double retiro = scanner.nextDouble();

                    if (retiro > 0 && retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro realizado con éxito.");
                        System.out.println("Nuevo saldo: $" + saldo);
                    } else {
                        System.out.println("No tienes saldo suficiente o la cantidad es inválida.");
                    }
                    break;

                case 4:
                    System.out.println("Últimos movimientos:");
                    System.out.println("- Consulta de saldo");
                    System.out.println("- Depósito / Retiro");
                    System.out.println("- Conversión de divisas");
                    break;

                case 5:
                    System.out.println("\nCONVERTIR DIVISAS");
                    System.out.println("1. MXN a USD");
                    System.out.println("2. USD a MXN");
                    System.out.println("3. MXN a EUR");
                    System.out.println("4. EUR a MXN");
                    System.out.println("5. USD a EUR");
                    System.out.println("6. EUR a USD");
                    System.out.print("Elige una conversión: ");
                    int conversion = scanner.nextInt();

                    System.out.print("Ingresa la cantidad a convertir: ");
                    double cantidad = scanner.nextDouble();

                    double resultado;

                    switch (conversion) {
                        case 1:
                            resultado = cantidad / 17.857142857142858;
                            System.out.println(cantidad + " MXN = " + resultado + " USD");
                            break;

                        case 2:
                            resultado = cantidad * 17.74;
                            System.out.println(cantidad + " USD = " + resultado + " MXN");
                            break;

                        case 3:
                            resultado = cantidad / 20.408163265306122;
                            System.out.println(cantidad + " MXN = " + resultado + " EUR");
                            break;

                        case 4:
                            resultado = cantidad * 20.53;
                            System.out.println(cantidad + " EUR = " + resultado + " MXN");
                            break;

                        case 5:
                            resultado = cantidad * 0.86;
                            System.out.println(cantidad + " USD = " + resultado + " EUR");
                            break;

                        case 6:
                            resultado = cantidad * 1.16;
                            System.out.println(cantidad + " EUR = " + resultado + " USD");
                            break;

                        default:
                            System.out.println("Opción de conversión no válida.");
                    }
                    break;

                case 0:
                    System.out.println("Has salido del sistema.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        scanner.close();
    }
}