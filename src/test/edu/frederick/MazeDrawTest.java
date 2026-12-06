package edu.frederick;

import org.junit.jupiter.api.Test;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import static org.junit.jupiter.api.Assertions.*;

class MazeDrawTest {

    @Test
    void testPaintComponentRendersWithoutError() {
        Node start = new Node(1, 20, 20, true, false);
        Node visited = new Node(2, 60, 20, false, false);
        visited.setState(Node.NodeState.VISITED);
        Node deadend = new Node(3, 60, 60, false, false);
        deadend.setState(Node.NodeState.DEADEND);
        Node end = new Node(4, 100, 100, false, true);

        Maze maze = new Maze(
                new Node[]{start, visited, deadend, end},
                new Arc[]{new Arc(1, 2,1.0), new Arc(2, 3, 1.0), new Arc(2, 4, 1.0)});

        MazeDraw mazeDraw = new MazeDraw(maze);
        mazeDraw.setSize(200, 200);

        // Create an off-screen image to simulate Swing's Graphics context
        BufferedImage canvas = new BufferedImage(200, 200, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = canvas.createGraphics();

        // Fill background white so we can verify drawn colors
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, 200, 200);

        assertDoesNotThrow(() -> mazeDraw.paintComponent(g2d));

        // Verify center of start node (20 + 10, 20 + 10) is GREEN
        assertEquals(Color.GREEN.getRGB(), canvas.getRGB(30, 30));

        // Verify center of visited node (60 + 10, 20 + 10) is RED
        assertEquals(Color.RED.getRGB(), canvas.getRGB(70, 30));

        // Verify center of end node (100 + 10, 100 + 10) is BLUE
        assertEquals(Color.BLUE.getRGB(), canvas.getRGB(110, 110));

        g2d.dispose();
    }

    @Test
    void testPaintComponentWithEmptyMaze() {
        Maze emptyMaze = new Maze(new Node[0], new Arc[0]);
        MazeDraw mazeDraw = new MazeDraw(emptyMaze);

        BufferedImage canvas = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = canvas.createGraphics();

        assertDoesNotThrow(() -> mazeDraw.paintComponent(g2d));
        g2d.dispose();
    }
}