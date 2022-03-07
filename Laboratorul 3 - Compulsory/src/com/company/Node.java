package com.company;

public abstract class Node {
    protected String name;
    protected String type;

    // constructor
    public Node(String name,String type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }


    @Override
    public String toString() {
        return "Node{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                '}' + "\n";
    }
}
