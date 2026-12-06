package edu.frederick;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

class MazeTest {

    private Node node1;
    private Node node2;
    private Node node3;
    private Maze maze;

    @BeforeEach
    void setUp() {
        node1 = new Node(10, 0, 0, true, false);
        node2 = new Node(20, 50, 50, false, false);
        node3 = new Node(30, 100, 100, false, true);

        Node[] nodes = {node1, node2, node3};
        Arc[] arcs = {
                new Arc(10, 20, 1.0),
                new Arc(20, 30, 1.0)
        };

        maze = new Maze(nodes, arcs);
    }

    @Test
    void testGetNodeIndexByNodeId() {
        assertEquals(0, maze.getNodeIndexByNodeId(10));
        assertEquals(1, maze.getNodeIndexByNodeId(20));
        assertEquals(2, maze.getNodeIndexByNodeId(30));
        assertEquals(-1, maze.getNodeIndexByNodeId(999));
    }

    @Test
    void testGetNodeByNodeId() {
        assertSame(node2, maze.getNodeByNodeId(20));
        assertNull(maze.getNodeByNodeId(999));
    }

    @Test
    void testManageNodeState() {
        maze.manageNodeState(20, Node.NodeState.VISITED);
        assertEquals(Node.NodeState.VISITED, maze.getNodeByNodeId(20).getState());
    }

    @Test
    void testManageNodeStateThrowsOnInvalidId() {
        // Current implementation accesses nodes[-1] if ID doesn't exist
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            maze.manageNodeState(999, Node.NodeState.DEADEND);
        });
    }

    @Test
    void testPrepopulateAdjacentNodes() {
        // Node 10 connects only to 20
        assertArrayEquals(new int[]{20}, node1.getAdjacentNodes());

        // Node 20 connects to both 10 and 30 (order may vary depending on loop direction)
        int[] adj20 = node2.getAdjacentNodes();
        assertEquals(2, adj20.length);
        Arrays.sort(adj20);
        assertArrayEquals(new int[]{10, 30}, adj20);

        // Node 30 connects only to 20
        assertArrayEquals(new int[]{20}, node3.getAdjacentNodes());
    }

    @Test
    void testGetStartNode() {
        assertSame(node1, maze.getStartNode());
    }

    @Test
    void testGetStartNodeReturnsNullWhenNoneSet() {
        Node[] noStartNodes = {
                new Node(1, 0, 0, false, false),
                new Node(2, 10, 10, false, true)
        };
        Maze emptyStartMaze = new Maze(noStartNodes, new Arc[0]);
        assertNull(emptyStartMaze.getStartNode());
    }
}