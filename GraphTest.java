import org.junit.Test;

import static org.junit.Assert.*;

public class GraphTest {

    @Test
    public void testAddEdge() {

        Graph graph = new Graph(2);

        graph.addCity("Guatemala");
        graph.addCity("Antigua");

        graph.addEdge(0, 1, 30);

        assertEquals(30, graph.getDistance(0, 1));
    }

    @Test
    public void testRemoveEdge() {

        Graph graph = new Graph(2);

        graph.addCity("Guatemala");
        graph.addCity("Antigua");

        graph.addEdge(0, 1, 30);

        graph.removeEdge(0, 1);

        assertEquals(999999, graph.getDistance(0, 1));
    }
}