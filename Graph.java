import java.util.ArrayList;

public class Graph {

    private static final int INF = 999999;

    private ArrayList<Ciudad> cities;

    private int[][] dist;

    private int[][] next;

    // Constructor
    public Graph(int size) {

        cities = new ArrayList<>();

        dist = new int[size][size];

        next = new int[size][size];

        // Inicializar matrices
        for (int i = 0; i < size; i++) {

            for (int j = 0; j < size; j++) {

                if (i == j) {
                    dist[i][j] = 0;
                } else {
                    dist[i][j] = INF;
                }

                next[i][j] = -1;
            }
        }
    }

    // Agregar ciudad
    public void addCity(String name) {

        cities.add(new Ciudad(name));
    }

    // Mostrar ciudades
    public void showCities() {

        System.out.println("Ciudades disponibles:");

        for (int i = 0; i < cities.size(); i++) {

            System.out.println(i + " - " + cities.get(i).getNombre());
        }
    }

    // Agregar conexión dirigida
    public void addEdge(int from, int to, int weight) {

        dist[from][to] = weight;

        next[from][to] = to;
    }

    // Eliminar conexión
    public void removeEdge(int from, int to) {

        dist[from][to] = INF;

        next[from][to] = -1;
    }

    // Algoritmo de Floyd-Warshall
    public void floydWarshall() {

        int V = cities.size();

        for (int k = 0; k < V; k++) {

            for (int i = 0; i < V; i++) {

                for (int j = 0; j < V; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF &&
                        dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];

                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    // Mostrar matriz de distancias
    public void printMatrix() {

        System.out.println("Matriz de Distancias:");

        for (int i = 0; i < cities.size(); i++) {

            for (int j = 0; j < cities.size(); j++) {

                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }

            System.out.println();
        }
    }

    // Mostrar ruta más corta
    public void printPath(int from, int to) {

        if (next[from][to] == -1) {

            System.out.println("No existe ruta");

            return;
        }

        System.out.print("Ruta más corta: ");

        int current = from;

        System.out.print(cities.get(current).getNombre());

        while (current != to) {

            current = next[current][to];

            System.out.print(" -> " + cities.get(current).getNombre());
        }

        System.out.println();

        System.out.println("Distancia total: "
                + dist[from][to] + " KM");
    }

    // Calcular centro del grafo
    public void graphCenter() {

        int minEccentricity = INF;

        int center = -1;

        for (int i = 0; i < cities.size(); i++) {

            int eccentricity = 0;

            for (int j = 0; j < cities.size(); j++) {

                eccentricity = Math.max(eccentricity, dist[i][j]);
            }

            if (eccentricity < minEccentricity) {

                minEccentricity = eccentricity;

                center = i;
            }
        }

        System.out.println("El centro del grafo es: "
                + cities.get(center).getNombre());
    }
}