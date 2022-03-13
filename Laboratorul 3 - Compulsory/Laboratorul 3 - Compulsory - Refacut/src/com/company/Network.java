package com.company;
import java.util.*;

public class Network {
    public List<Node> nodes = new ArrayList<Node>() ;

    // constructors
    public Network(){}
    public Network(List<Node> nodes) {
        this.nodes = nodes;
    }

    // setters
    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    // getters
    public List<Node> getNodes() {
        return nodes;
    }

    public void addNode(Node node) {
        nodes.add(node);
    }

    @Override
    public String toString() {
        Collections.sort(nodes);
        return "Network{" +
                "nodes=" + nodes +
                '}';
    }
}
