package edu.frederick;

public class MazeEscape {

    Maze maze;
    boolean isDone = false;

    public MazeEscape(Maze maze) {

        this.maze = maze;
    }

    public boolean escape(Node[] path) {
        Node current = path[path.length - 1];
        if (current.isEnd()) {
            isDone = true;
            return true;
        }
        for (int i = 0; i < current.adjacentNodes.length; i++) {
            int adjacentNodeId = current.adjacentNodes[i];
            Node adjacentNode = maze.getNodeByNodeId(adjacentNodeId);
            if (current.adjacentNodes.length == 1 && adjacentNode.getState() == Node.NodeState.VISITED) {
                //maze.manageNodeState(adjacentNodeId, Node.NodeState.DEADEND);
                maze.manageNodeState(current.getNodeID(), Node.NodeState.DEADEND);
            }
            if (adjacentNode.getState() == Node.NodeState.UNVISITED) {
                maze.manageNodeState(adjacentNodeId, Node.NodeState.VISITED);
                Node[] newPath = new Node[path.length + 1];
                System.arraycopy(path, 0, newPath, 0, path.length);
                newPath[newPath.length - 1] = adjacentNode;
                if (escape(newPath)) {
                    return true;
                }
            }
        }
        return false;

    }

}
