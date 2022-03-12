package com.company;

public abstract class Node implements Comparable<Node> {
    protected String name;

    // constructor
    public Node(){}
    public Node(String name) {
        this.name = name;
    }

    // getters
    public String getName() {
        return name;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Node{" +
                "name='" + name + '\'' +
                '}';
    }

    // metoda folosita pentru Collection.sort din clasa Network
    @Override
    public int compareTo(Node other) {
        return this.name.compareTo(other.name);
        //not safe, check if name is null before
    }
}
