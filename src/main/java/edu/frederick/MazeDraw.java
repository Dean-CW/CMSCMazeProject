package edu.frederick;

//
// MazeDraw
// Maze draw draws Maze objects to a 2-D window.  
// It is an extension of JPanel, a basic class in a windowing library called Swing. 
// The main routine, paintComponent, is a "callback," invoked by the graphics 
// framework when the window needs to be drawn.
// MazeDraw assumes you have a class called Maze which stores your maze. If you
// prefer to call your maze something else, replace accordingly. 
// Included here is the basic setup for the drawing, and three utility routines,
// two for nodes (you can draw them either as circles or squares), and one for arcs.
// Make your own choices for colors.  If you are so inclined, by all means improve
// the look of this drawing code as much as you wish.  But the code here is enough
// to do the assignment.  You will need to fill in the parts where you get the actual
// node and arc data from your maze object.  These are indicated with comments.  

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Line2D;
import javax.swing.JPanel;

public class MazeDraw extends JPanel {

    // The maze being drawn; provided to constuctor
    private Maze maze;

    // Size of nodes of screen, in user space coordinates
    private final int nodeSize = 20;

    public MazeDraw( Maze mz ) {
        maze = mz;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cast the standard Graphics object to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        // Enable anti-aliasing for smoother shapes and text
        g2d.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        //maze.readFiles();
        Node[] nodes = maze.getNodes();
        Arc[] arcs = maze.getArcs();

        // Loop through list of arcs.
        // We presume these are accessible in some way through the maze object. 
        for (Arc arc : arcs) {
            int nodeID1 = arc.getNodeId1();
            int nodeID2 = arc.getNodeId2();
            int x0 = -1;
            int y0 = -1;
            int x1 = -1;
            int y1 = -1;
            for (Node node : nodes) {
                if (node.getNodeID() == nodeID1) {
                    x0 = node.getxCoord();
                    y0 = node.getyCoord();
                } else if (node.getNodeID() == nodeID2) {
                    x1 = node.getxCoord();
                    y1 = node.getyCoord();
                } else {
                    continue;
                }
            }
            // (x0,yo) and (x1, y1) are the coordinates of the nodes at
            // each end of the arc. These are stored in the nodes file.
            if (x0 >=0 && y1 >= 0 && x1 >= 0 && y1 >= 0) {
                drawArc(g2d, x0, y0, x1, y1);
            } else {
                System.out.println("Something went wrong in the mapping of arcs and nodes");
            }
        }

        // Loop through list of nodes, draw all nodes
        // Nodes are drawn after arcs so that node shapes appear on top.
        // x and y coordinates are from nodes file. 
        // Color of node should be set according to node's role:
        // start, end, in the path, not in the path. 
        // The Color class has many predefined colors like Color.GREEN, Color.BLUE, Color.RED, etc. 
        for (Node node : nodes) {

            // You can draw as either circles or squares,
            // or if you prefer, a shape of your own devising.
            Color color = Color.GRAY;
            if (node.isStart()) {
                color = Color.GREEN;
            } else if (node.isEnd()) {
                color = Color.BLUE;
            } else if (node.getState() == Node.NodeState.VISITED) {
                color = Color.RED;
            } else if (node.getState() == Node.NodeState.DEADEND){
                color = Color.BLACK;
            }
            drawCircleNode( g2d, node.getxCoord(), node.getyCoord(), color);
        }
    }

    // Currently we are not using this routine; suppress the warning to that effect. 
    @SuppressWarnings("unused")
    private void drawSquareNode( Graphics2D g2d, int xcoord, int ycoord, Color color) {
        Rectangle2D rect = new Rectangle2D.Double( xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor( color );
        g2d.fill(rect);
    }

    private void drawCircleNode( Graphics2D g2d,  int xcoord, int ycoord, Color color ) {
        Ellipse2D ellipse = new Ellipse2D.Double( xcoord, ycoord, nodeSize, nodeSize);
        g2d.setColor( color );
        g2d.fill(ellipse);
    }

    private void drawArc( Graphics2D g2d, int x0, int y0, int x1, int y1 ) {
        g2d.setColor(Color.GRAY);
        g2d.setStroke(new BasicStroke(2.0f));
        // Line endpoints offset by half the size value so they land in centers of nodes
        g2d.draw( new Line2D.Double(x0+nodeSize/2, y0+nodeSize/2, x1+nodeSize/2, y1+nodeSize/2) );
    }
}
