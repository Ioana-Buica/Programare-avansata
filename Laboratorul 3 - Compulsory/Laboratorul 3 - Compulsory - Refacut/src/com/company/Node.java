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
    // verifica daca nodul la care suntem are nume
    // daca are apeleaza functia compareTo
    // daca nu are returneaza un nr. mai mare ca 0, 
    // pt a fi pus la finalul listei
    @Override
    public int compareTo(Node other) {
        if(this.name != null)
            return this.name.compareTo(other.name);
        return 1;
    }
}
