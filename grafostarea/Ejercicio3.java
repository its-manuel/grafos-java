package grafostarea;

public class Ejercicio3 {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(7);
        int[][] arcos = {
            {1, 0}, {1, 2}, {1, 3}, {1, 4}, {1, 5},
            {6, 0}, {6, 2}, {6, 3}, {6, 4}, {6, 5},
            {0, 2}, {4, 5}
        };
        for (int[] arco : arcos) {
            grafo.agregarArista(arco[0], arco[1]);
        }
        System.out.println("EJERCICIO 3: 7 nodos y grado 5");
        grafo.mostrarMatriz();
        grafo.mostrarGrados();
    }
}
