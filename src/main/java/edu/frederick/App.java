package edu.frederick;
//
// CMSC 131 Maze Project
// These sample files illustrate drawing of the maze. 
// They presume you have a class Maze which stores the maze,
// and through which its node and arc data, as well as solution data,
// can be accessed.  

import javax.swing.JFrame;
import javax.swing.SwingUtilities;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class App 
{
    public static void main( String[] args )
    {
        // read and store the maze
        Maze maze = stageMaze(new File("./resources/sample_maze4.nodes.txt"), new File("./resources/sample_maze4.arcs.txt"));
        // TODO:  solve the maze
        // draw to screen window
        drawMaze( "Sample Maze", maze );
    }

    // Draw maze to window on screen. 
    // Must be called from main(); cannot be called from unit tests.  
    // This function call makes a drawing window and uses the MazeDraw object to render it. 
    // Requires imports: SwingUtilities, JFrame
    public static void drawMaze( String windowTitle, Maze maze ) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame( windowTitle );
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new MazeDraw( maze ));

            // coordinate system starts at upper left corner
            frame.setSize(600, 450);
            frame.setLocationRelativeTo(null); // Center on screen
            frame.setVisible(true);
        });
    }

// JS: Dean, you have a lot of good code here to read the files and make a Maze,
// but it does not belong in your App class. The App should have nothing but a small
// main(), and the draw() function.  All these other routines belong in a factory
// object, which you could call MazeBuilder or MazeReader or something like that.  
    private static Maze stageMaze(File nodesFile, File arcsFile) {
        Node[] nodes;
        Arc[] arcs;
        try {
            nodes = readNodes(nodesFile);
            arcs = readArcs(arcsFile);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }
        return new Maze(nodes, arcs);
    }

// JS: no Solve routine is needed here, it would be part of your MazeEscape.  
    private static Maze solveMaze(Maze maze)
    {
        System.out.println("I will now solve the maze");
        return maze;
    }

    private static Node[] readNodes(File nodesFile) throws FileNotFoundException, Exception {
        if (!nodesFile.canRead()) {
            throw new FileNotFoundException("Cannot read nodes file: " + nodesFile.getAbsolutePath());
        }
        Node[] nodes;
        int  countrow = 0;

// JS: this line-counting code should be in its own method, which could then
// be used for both nodes and arcs
        try (BufferedReader reader = new BufferedReader(new FileReader(nodesFile))) {
            while (reader.readLine() != null) {
                countrow++;
            }
        } catch (Exception e) {
            throw e;
        }  
        
        nodes = new Node[countrow];

        try (BufferedReader reader = new BufferedReader(new FileReader(nodesFile))) {
            String row;
            int i = 0;
            while ((row = reader.readLine()) != null) {
                String[] fields = row.split(",");

// JS: I would do the parsing here, to make these ints before you pass them to the Node.
// I don't think storing them here as Strings buys you much. 
                String nodeId = fields[0];
                String xCoord = fields[1];
                String yCoord = fields[2];

// JS: Something called "boolVal" but of type String is a clear red flag!
// Using two booleans for isStart and isEnd also is clumsy, and gets into 
// consistency issues (what if both were set true?). What you want here is an enum.
// Please see: https://docs.oracle.com/javase/tutorial/java/javaOO/enum.html
                String boolVal = new String("");
                boolean isStart = false;
                boolean isEnd = false;
                if (fields.length == 4) {
                    boolVal = fields[3];
                    if (boolVal.equals("Start")) {
                        isStart = true;
                        isEnd = false;
                    } else if (boolVal.equals("End")) {
                        isStart = false;
                        isEnd = true;
                    } else {
                        isStart = false;
                        isEnd = false;
                    }
                } 
            Node node = new Node(Integer.parseInt(nodeId), Integer.parseInt(xCoord), Integer.parseInt(yCoord), isStart,    isEnd);
            nodes[i] = node;
            i++;
            }
// Js: catch the specific exception you are worried about.
// In this case it would be a ParseException
        } catch (Exception e) {
            throw e;
        }
    return nodes;
    }


    private static Arc[] readArcs(File arcsFile) {
        if (!arcsFile.canRead()) {
            return null;
        }

        Arc[] arcs;
        int  countrow = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(arcsFile))) {
            while (reader.readLine() != null) {
                countrow++;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }  
        
        arcs = new Arc[countrow];

        try (BufferedReader reader = new BufferedReader(new FileReader(arcsFile))) {
            String row;
            int i = 0;
            while ((row = reader.readLine()) != null) {
                String[] fields = row.split(",");
                String nodeId1 = fields[0];
                String nodeId2 = fields[1];
                String length = fields[2];
                Arc arc = new Arc(Integer.parseInt(nodeId1), Integer.parseInt(nodeId2), Double.parseDouble(length));
            arcs[i] = arc;
            i++;
            }
        } catch (Exception e) {
        System.out.println(e.getMessage());
        e.printStackTrace();
        return null;
    }
    return arcs;
    }
}