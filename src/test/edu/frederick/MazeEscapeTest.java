package edu.frederick;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MazeEscapeTest {
    private Node node1;
    private Node node2;
    private Node node3;
    private Maze maze;
    @Test
    void testSuccessfulEscape() {
        node1 = new Node(10, 0, 0, true, false);
        node2 = new Node(20, 50, 50, false, false);
        node3 = new Node(30, 100, 100, false, true);

        Node[] nodes = {node1, node2, node3};
        Arc[] arcs = {
                new Arc(10, 20, 1.0),
                new Arc(20, 30, 1.0)
        };

        maze = new Maze(nodes, arcs);

        MazeEscape mazeEscape = new MazeEscape(maze);
        Node startNode = maze.getStartNode();
        Node[] initialPath = {startNode};
        boolean result = mazeEscape.escape(initialPath);
        assertTrue(result);
    }

    @Test
    void testUnsuccessfulEscape() {
        node1 = new Node(10, 0, 0, true, false);
        node2 = new Node(20, 50, 50, false, false);
        node3 = new Node(30, 100, 100, false, true);

        Node[] nodes = {node1, node2, node3};
        Arc[] arcs = {
                new Arc(10, 20, 1.0)
                // No arc leading to the end node
        };

        maze = new Maze(nodes, arcs);

        MazeEscape mazeEscape = new MazeEscape(maze);
        Node startNode = maze.getStartNode();
        Node[] initialPath = {startNode};
        boolean result = mazeEscape.escape(initialPath);
        assertFalse(result); // Assuming the maze is not escapable
    }
}