package grafostarea;

public class Ejercicio5 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 5: vértices y arcos por teclado");
        int n = Teclado.leerEntero("Ingrese el número de vértices (6 a 30): ", 6, 30);
        Grafo grafo = new Grafo(n);
        int ultimo = n - 1;

        int central = Teclado.leerEntero("Nodo que tendrá grado 5 (0 a " + ultimo + "): ", 0, ultimo);
        while (grafo.grado(central) < Grafo.GRADO_MAXIMO) {
            int destino = Teclado.leerEntero("Nodo adyacente " + (grafo.grado(central) + 1)
                    + " de 5: ", 0, ultimo);
            if (!grafo.agregarArista(central, destino)) {
                System.out.println("No permitido: nodo repetido o igual al central.");
            }
        }

        System.out.println("\nArcos adicionales (escriba -1 para terminar)");
        while (true) {
            int origen = Teclado.leerEntero("Origen: ", -1, ultimo);
            if (origen == -1) {
                break;
            }
            int destino = Teclado.leerEntero("Destino: ", 0, ultimo);
            if (grafo.agregarArista(origen, destino)) {
                System.out.println("Arco agregado.");
            } else {
                System.out.println("No permitido: arco repetido, lazo o superaría el grado 5.");
            }
        }
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
