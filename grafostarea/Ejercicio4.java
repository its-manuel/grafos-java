package grafostarea;

public class Ejercicio4 {
    public static void main(String[] args) {
        System.out.println("EJERCICIO 4: vértices por teclado, arcos automáticos");
        int n = Teclado.leerEntero("Ingrese el número de vértices (6 a 30): ", 6, 30);
        Grafo grafo = new Grafo(n);

        // El nodo 0 se une con 5 nodos: así obtiene grado 5
        for (int i = 1; i <= Grafo.GRADO_MAXIMO; i++) {
            grafo.agregarArista(0, i);
        }
        // Cadena entre los demás nodos para que el grafo sea conexo
        for (int i = 1; i < n - 1; i++) {
            grafo.agregarArista(i, i + 1);
        }
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
