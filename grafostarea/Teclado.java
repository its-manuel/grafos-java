package grafostarea;

import java.util.Scanner;

/** Lectura validada de números enteros por teclado. */
public class Teclado {
    private static final Scanner entrada = new Scanner(System.in);

    public static int leerEntero(String mensaje, int minimo, int maximo) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            try {
                int valor = Integer.parseInt(texto);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                // no es un número: se vuelve a pedir
            }
            System.out.println("Valor no válido, intente de nuevo.");
        }
    }
}
