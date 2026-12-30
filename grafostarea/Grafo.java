package grafostarea;

/** Grafo no dirigido representado con una matriz de adyacencia. */
public class Grafo {
    public static final int GRADO_MAXIMO = 5;

    private final int[][] matrizAdyacencia;
    private final int numVertices;

    // Constructor: inicializa la matriz de adyacencia con ceros
    public Grafo(int numVertices) {
        this.numVertices = numVertices;
        matrizAdyacencia = new int[numVertices][numVertices];
    }

    // Agrega una arista; devuelve false si no es válida
    public boolean agregarArista(int origen, int destino) {
        if (origen < 0 || origen >= numVertices || destino < 0 || destino >= numVertices
                || origen == destino || matrizAdyacencia[origen][destino] == 1
                || grado(origen) >= GRADO_MAXIMO || grado(destino) >= GRADO_MAXIMO) {
            return false;
        }
        matrizAdyacencia[origen][destino] = 1;
        matrizAdyacencia[destino][origen] = 1; // Grafo no dirigido
        return true;
    }

    // Grado: número de vértices adyacentes a un nodo
    public int grado(int vertice) {
        int total = 0;
        for (int j = 0; j < numVertices; j++) {
            total += matrizAdyacencia[vertice][j];
        }
        return total;
    }

    public void mostrarMatriz() {
        System.out.println("Matriz de Adyacencia:");
        System.out.print("    ");
        for (int j = 0; j < numVertices; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("%3d ", i);
            for (int j = 0; j < numVertices; j++) {
                System.out.printf("%3d", matrizAdyacencia[i][j]);
            }
            System.out.println();
        }
    }

    public void mostrarGrados() {
        int mayor = 0;
        int suma = 0;
        System.out.println("\nVértices adyacentes y grado:");
        for (int i = 0; i < numVertices; i++) {
            System.out.print("Nodo " + i + " -> ");
            for (int j = 0; j < numVertices; j++) {
                if (matrizAdyacencia[i][j] == 1) {
                    System.out.print(j + " ");
                }
            }
            System.out.println("(grado " + grado(i) + ")");
            mayor = Math.max(mayor, grado(i));
            suma += grado(i);
        }
        System.out.println("\nNúmero de nodos: " + numVertices);
        System.out.println("Número de arcos: " + suma / 2);
        System.out.println("Grado del grafo (máximo): " + mayor);
    }
}
