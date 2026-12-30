package grafostarea;

public class Ejercicio1 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);
        int[][] arcos = {
            {0, 1}, {0, 2}, {0, 3}, {0, 4}, {0, 5},
            {1, 2}, {3, 4}, {5, 6}
        };
        for (int[] arco : arcos) {
            grafo.agregarArista(arco[0], arco[1]);
        }
        System.out.println("EJERCICIO 1: 7 nodos y grado 5");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
