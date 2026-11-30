package edu.frederick;

public class Maze {



    Node[] nodes;
    Arc[] arcs;

    public Maze(Node[] nodes, Arc[] arcs) {
        this.nodes = nodes;
        this.arcs = arcs;
    }
    public Node[] getNodes() {
        return nodes;
    }

    public void setNodes(Node[] nodes) {
        this.nodes = nodes;
    }

    public Arc[] getArcs() {
        return arcs;
    }

    public void setArcs(Arc[] arcs) {
        this.arcs = arcs;
    }
}
