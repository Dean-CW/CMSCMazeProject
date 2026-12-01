package edu.frederick;

public class Maze {


// JS: This is a good start.  You will also want a routine to get a node by ID.
// as you think more about the solver you may discover some other ways the Maze
// object can provide helpfu data.  Don't limit yourself to just handing out the 
// arrays of arcs and nodes -- if there are helpful data access methods, put them here. 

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
