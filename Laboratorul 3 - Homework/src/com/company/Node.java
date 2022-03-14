package com.company;
import java.util.*;

public abstract class Node implements Comparable<Node> {
    protected String name;
    private Map<Node, Integer> cost = new HashMap<>();

    // contructors
    public Node() {
    }
    public Node(String name) {
        this.name = name;
    }
    public Node(Map<Node, Integer> cost) {
        this.cost = cost;
    }
    public Node(Map<Node, Integer> cost, String name) {
        this.cost = cost;
        this.name = name;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }
    public void setCost(Node node, int value) {
        cost.put(node, value);
    }

    //getters
    public Map<Node, Integer> getCost() {
        return cost;
    }
    public String getName() {
        return this.name;
    }

    // metoda folosita pentru Collection.sort din clasa Network
    // verifica daca nodul la care suntem are nume
    // daca are apeleaza functia compareTo
    // daca nu are, returneaza un nr. mai mare ca 0,
    // pt a fi pus la finalul listei
    public int compareTo(Node other) {
        if(this.name != null)
            return this.name.compareTo(other.name);
        return 1;
    }

    @Override
    public String toString() {
        String save = new String();
        for (Node key: cost.keySet()) {
            save = save + "'" + this.name + "'->'" + key.getName() + "' = " + cost.get(key) + "\n";
        }
        return "name=" + name + "\n" + save  ;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Node node = (Node) o;
        return Objects.equals(name, node.name) && Objects.equals(cost, node.cost);
    }
}
