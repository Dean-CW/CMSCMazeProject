package edu.frederick;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.File;
import java.io.FileNotFoundException;

public class AppTest {
    @Test
    void testSampleMazeLoadsSuccesfully() {
        File nodesFile = new File("resources/sample_maze4.nodes.txt");
        File arcsFile = new File("resources/sample_maze4.arcs.txt");
        
        assertTrue(nodesFile.canRead());
        assertTrue(arcsFile.canRead());
    }

    @Test
    void testReadNodes() throws Exception {
        File nodesFile = new File("resources/sample_maze4.nodes.txt");
        Node[] nodes = App.readNodes(nodesFile);
        
        assertEquals(59, nodes.length);
        assertEquals(5, nodes[0].getNodeID());
        assertEquals(210, nodes[0].getxCoord());
        assertEquals(10, nodes[0].getyCoord());
    }

    @Test
    void testReadNodesFindsStartAndEnd() throws Exception {
    Node[] nodes = App.readNodes(new File("resources/sample_maze4.nodes.txt"));
    
    assertTrue(App.readNodes(new File("resources/sample_maze4.nodes.txt"))[6].isStart());
    assertTrue(nodes[nodes.length - 1].isEnd());
    }

    @Test
    void testReadArcs() {
        File arcsFile = new File("resources/sample_maze4.arcs.txt");
        Arc[] arcs = App.readArcs(arcsFile);
        
        assertEquals(59, arcs.length);
        assertEquals(5, arcs[0].getNodeId1());
        assertEquals(6, arcs[0].getNodeId2());
        assertEquals(1.0, arcs[0].getLength(), 0.0001);
    }

    @Test
    void testStageMaze() throws Exception {
        File nodesFile = new File("resources/sample_maze4.nodes.txt");
        File arcsFile = new File("resources/sample_maze4.arcs.txt");
        Maze maze = App.stageMaze(nodesFile, arcsFile);
        
        assertNotNull(maze);
        assertEquals(59, maze.getNodes().length);
        assertEquals(59, maze.getArcs().length);
        assertNotNull(maze.getStartNode());
    }

    @Test
    void testReadNodesWithInvalidFile() {
        File invalidNodeFile = new File("resources/nonexistent.nodes.txt");
        assertThrows(FileNotFoundException.class, () -> {
            App.readNodes(invalidNodeFile);
        });
    }

    @Test
    void testReadArcsWithInvalidFile() {
        File invalidArcFile = new File("resources/nonexistent.arcs.txt");
        Arc[] arcs = App.readArcs(invalidArcFile);
        assertNull(arcs);
    }
}
