package edu.frederick;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NodeTest {

    @Test
    void testConstructorAndGetters() {
        Node node = new Node(1, 100, 200, true, false);

        assertEquals(1, node.getNodeID());
        assertEquals(100, node.getxCoord());
        assertEquals(200, node.getyCoord());
        assertTrue(node.isStart());
        assertFalse(node.isEnd());
        assertEquals(Node.NodeState.UNVISITED, node.getState());
        assertNull(node.getAdjacentNodes());
    }

    @Test
    void testSettersAndStateTransitions() {
        Node node = new Node(2, 50, 75, false, false);

        node.setStart(true);
        node.setEnd(true);
        assertTrue(node.isStart());
        assertTrue(node.isEnd());

        node.setState(Node.NodeState.VISITED);
        assertEquals(Node.NodeState.VISITED, node.getState());

        node.setState(Node.NodeState.DEADEND);
        assertEquals(Node.NodeState.DEADEND, node.getState());
    }

    @Test
    void testAdjacentNodesAndToString() {
        Node node = new Node(3, 10, 20, false, true);

        // When adjacentNodes is null
        assertEquals("NodeID: 3is located at: 10, 20 and has 0 adjacent nodes", node.toString());

        // When adjacentNodes is populated
        int[] neighbors = {1, 2, 4};
        node.setAdjacentNodes(neighbors);
        assertArrayEquals(neighbors, node.getAdjacentNodes());
        assertEquals("NodeID: 3is located at: 10, 20 and has 3 adjacent nodes", node.toString());
    }
}
