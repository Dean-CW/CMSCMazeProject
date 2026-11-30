package edu.frederick;

public class Arc {

    int nodeId1;
    int nodeId2;
    double length;

    public Arc(int nodeId1, int nodeId2, double length) {
        this.nodeId1 = nodeId1;
        this.nodeId2 = nodeId2;
        this.length = length;
    }

    public int getNodeId1() {
        return nodeId1;
    }

    public void setNodeId1(int nodeId1) {
        this.nodeId1 = nodeId1;
    }

    public int getNodeId2() {
        return nodeId2;
    }

    public void setNodeId2(int nodeId2) {
        this.nodeId2 = nodeId2;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }



}
