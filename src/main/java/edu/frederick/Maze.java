package edu.frederick;

public class Maze {
    Node[] nodes;
    Arc[] arcs;

    public Maze(Node[] nodes, Arc[] arcs) {
        this.nodes = nodes;
        this.arcs = arcs;
        prepopulateAdjacentNodes();
    }

    public Node[] getNodes() {
        return nodes;
    }

    public int getNodeIndexByNodeId(int nodeId) {
        for (int i = 0; i < nodes.length; i++) {
            if (nodes[i].getNodeID() == nodeId){
                return i;
            }
        }
        return -1;
    }

    public Node getNodeByNodeId(int nodeId) {
        int index = getNodeIndexByNodeId(nodeId);
        if (index >=0) {
            return nodes[index];
        }
        else {
            return null;
        }
    }

    public Arc[] getArcs() {
        return arcs;
    }

    public void manageNodeState(int nodeId, Node.NodeState state)
    {
        //Update the node state in the nodes array
        int nodeIndex = getNodeIndexByNodeId(nodeId);
        nodes[nodeIndex].setState(state);

    }

    private void prepopulateAdjacentNodes()
    {
        for (int i = 0; i < getNodes().length; i++) {
            int adjacentNodeCount = 0;
            Node node = getNodes()[i];
            for (Arc arc : getArcs()) {
                if (node.getNodeID() == arc.getNodeId1() || node.getNodeID() == arc.getNodeId2()) {
                    adjacentNodeCount++;
                }
            }
            int[] adjacentNodes = new int[adjacentNodeCount];
            for (Arc arc : getArcs()) {
                if (arc.getNodeId1() == node.getNodeID()) {
                    int node2ID = arc.getNodeId2();
                    for (Node node2 : getNodes()) {
                        if (node2ID == node2.getNodeID()) {
                            adjacentNodes[adjacentNodeCount - 1] = node2.getNodeID();
                            adjacentNodeCount--;
                        }
                    }
                }
                if (arc.getNodeId2() == node.getNodeID()) {
                    int node2ID = arc.getNodeId1();
                    for (Node node2 : getNodes()) {
                        if (node2ID == node2.getNodeID()) {
                            adjacentNodes[adjacentNodeCount - 1] = node2.getNodeID();
                            adjacentNodeCount--;
                        }
                    }
                }
            }
            node.setAdjacentNodes(adjacentNodes);
        }
    }

    public Node getStartNode() {
        for (Node node : nodes) {
            if (node.isStart()) {
                return node;
            }
        }
        return null; // or throw an exception if no start node is found
    }
}
