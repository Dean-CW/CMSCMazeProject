package edu.frederick;

public class Node {
    int nodeId;
    int xCoord;
    int yCoord;
    boolean isStart;
    boolean isEnd;

    Node(int nodeId, int xCoord, int yCoord, boolean isStart, boolean isEnd) {
        this.nodeId = nodeId;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.isStart = isStart;
        this.isEnd = isEnd;
    }

    public int getNodeId() {
        return nodeId;
    }

    public void setNodeId(int nodeId) {
        this.nodeId = nodeId;
    }

    public int getxCoord() {
        return xCoord;
    }

    public void setxCoord(int xCoord) {
        this.xCoord = xCoord;
    }

    public int getyCoord() {
        return yCoord;
    }

    public void setyCoord(int yCoord) {
        this.yCoord = yCoord;
    }

    public boolean isStart() {
        return isStart;
    }

    public void setStart(boolean start) {
        isStart = start;
    }

    public boolean isEnd() {
        return isEnd;
    }

    public void setEnd(boolean end) {
        isEnd = end;
    }



}
