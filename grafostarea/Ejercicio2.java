package grafostarea;

public class Ejercicio2 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);
        int[][] arcos = {
            {3, 0}, {3, 1}, {3, 2}, {3, 4}, {3, 5},
            {0, 1}, {1, 2}, {4, 5}, {5, 6}, {6, 0}
        };
        for (int[] arco : arcos) {
            grafo.agregarArista(arco[0], arco[1]);
        }
        System.out.println("EJERCICIO 2: 7 nodos y grado 5");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
