package com.company;
import java.util.*;
import java.util.stream.Collectors;

public class Network {
    public List<Node> nodes = new ArrayList();

    // constructors
    public Network() {
    }
    public Network(List<Node> nodes) {
        this.nodes = nodes;
    }

    //setters
    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }
    public void addNode(Node node) {
        this.nodes.add(node);
    }

    //getters
    public List<Node> getNodes() {
        return this.nodes;
    }
    public List<Node> getNodesThatAreIdentifiable(){
        List<Node> nodesIdentiable = new ArrayList();

        for (Node node : nodes) {
            if (node.getClass() == Computer.class)
                nodesIdentiable.add(node);
            if (node.getClass() == Router.class)
                nodesIdentiable.add(node);
        }

      return nodesIdentiable;
    }

    public String toString() {
        Collections.sort(nodes);
        return "Network{" + this.nodes + "}";
    }

    public Integer shortestRoadTime(Node start,Node finish){

        if(start.equals(finish) || start.getCost().size() == 0)
            return 0;

        int valueMin = 10000;

        for(Node key: start.getCost().keySet() ) {
            int value = start.getCost().get(key) + shortestRoadTime(key, finish);
            if (value < valueMin) {
                valueMin = value;
            }
        }
        return valueMin;
    }

    public void allTheShortestTimesFromAnIdentifiableToAnother(){
        List<Node> nodesIdentiable = getNodesThatAreIdentifiable();

        for (Node nodeStart : nodesIdentiable) {
            if(nodes.contains(nodeStart)){
                for (Node nodeFinish : nodesIdentiable) {
                    if(nodes.contains(nodeFinish) && nodeFinish.equals(nodeStart) != true){
                        if(shortestRoadTime(nodeStart,nodeFinish) == 0)
                            System.out.println(nodeStart.getName() + " -> " + nodeFinish.getName() + " = nu exista drum");
                        else
                            System.out.println(nodeStart.getName() + " -> " + nodeFinish.getName() + " = " + shortestRoadTime(nodeStart,nodeFinish));
                    }
                }
            }
        }


    }
}
