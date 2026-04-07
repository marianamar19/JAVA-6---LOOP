package Retos;

public class Seis {
    public static void main(String[] args) {

        int a = 0, b = 1;

        System.out.print(a + " " + b + " ");

        for (int i = 0; ; i++) {
            int siguiente = a + b;

            if (siguiente > 89) {
                break;
            }

            System.out.print(siguiente + " ");

            a = b;
            b = siguiente;
        }
    }
}
