package edu.frederick;

public class Node {
    enum NodeState {
        UNVISITED,
        VISITED,
        DEADEND
    }
    int nodeID;
    int xCoord;
    int yCoord;
    int[] adjacentNodes;
    NodeState state = NodeState.UNVISITED;

    boolean isStart = false;
    boolean isEnd = false;

    public Node(int nodeID,int xCoord, int yCoord, boolean isStart, boolean isEnd) {
        this.nodeID = nodeID;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.isStart = isStart;
        this.isEnd = isEnd;
    }

    public boolean isStart() {
        return isStart;
    }

    public boolean isEnd() {
        return isEnd;
    }

    public void setStart(boolean start) {
        isStart = start;
    }

    public void setEnd(boolean end) {
        isEnd = end;
    }

    public int getNodeID() {
        return nodeID;
    }

    public int getxCoord() {
        return xCoord;
    }

    public int getyCoord() {
        return yCoord;
    }

    public NodeState getState() {
        return state;
    }

    public void setState(NodeState state) {
        this.state = state;
    }

    public int[] getAdjacentNodes() {
        return adjacentNodes;
    }

    public void setAdjacentNodes(int[] adjacentNodes) {
        this.adjacentNodes = adjacentNodes;
    }

    public String toString() {
        if (getAdjacentNodes() == null) {
            return "NodeID: " + getNodeID() + "is located at: " + getxCoord() + ", " + getyCoord() + " and has " + 0 + " adjacent nodes";
        }
        return "NodeID: " + getNodeID() + "is located at: " + getxCoord() + ", " + getyCoord() + " and has " + getAdjacentNodes().length + " adjacent nodes";
    }


}
