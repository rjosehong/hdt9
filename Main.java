import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph(5);

        graph.addCity("Guatemala");
        graph.addCity("Antigua");
        graph.addCity("Escuintla");
        graph.addCity("Mixco");
        graph.addCity("Amatitlan");

        graph.addEdge(0, 1, 30);
        graph.addEdge(1, 2, 25);
        graph.addEdge(2, 4, 20);
        graph.addEdge(0, 3, 10);
        graph.addEdge(3, 4, 15);

        graph.floydWarshall();

        Scanner sc = new Scanner(System.in);

        int option;

        do {

            System.out.println("MENÚ");
            System.out.println("1. Mostrar matriz de distancias");
            System.out.println("2. Mostrar ruta más corta");
            System.out.println("3. Eliminar conexión");
            System.out.println("4. Mostrar centro del grafo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            option = sc.nextInt();

            switch (option) {

                case 1:

                    System.out.println();
                    graph.printMatrix();

                    break;

                case 2:

                    System.out.println();

                    graph.showCities();

                    System.out.print("\nIngrese ciudad origen (índice): ");
                    int from = sc.nextInt();

                    System.out.print("Ingrese ciudad destino (índice): ");
                    int to = sc.nextInt();

                    System.out.println();

                    graph.printPath(from, to);

                    break;

                case 3:

                    System.out.println();

                    graph.showCities();

                    System.out.print("\nEliminar conexión desde (índice): ");
                    int a = sc.nextInt();

                    System.out.print("Eliminar conexión hacia (índice): ");
                    int b = sc.nextInt();

                    graph.removeEdge(a, b);

                    graph.floydWarshall();

                    System.out.println("\nConexión eliminada correctamente.");

                    break;

                case 4:

                    System.out.println();

                    graph.graphCenter();

                    break;

                case 5:

                    System.out.println("\nPrograma finalizado.");

                    break;

                default:

                    System.out.println("\nOpción inválida.");
            }

        } while (option != 5);

        sc.close();
    }
}