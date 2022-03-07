package com.company;
import java.sql.Array;
import java.util.*;

public class Network {
    public ArrayList<Node> nodes = new ArrayList<Node>() ;

    // constructors
    public Network(){}
    public Network(ArrayList<Node> nodes) {
        this.nodes = nodes;
    }

    // setters
    public void setNode(Node node) {
        this.nodes.add(node);
    }
    public void setNodes(ArrayList<Node> nodes) {
        this.nodes = nodes;
    }

    // sort by their names
    public void sort(){
        ArrayList<Node> copy = nodes;
        Collections.sort(this.nodes, new Comparator<Node>() {
            @Override
            public int compare(Node o1, Node o2) {
                return o1.name.compareTo(o2.name);
            }
        });
    }

    @Override
    public String toString() {
        return "Network{" +
                "nodes=" + "\n" + nodes +
                "\n" + '}';
    }
}
