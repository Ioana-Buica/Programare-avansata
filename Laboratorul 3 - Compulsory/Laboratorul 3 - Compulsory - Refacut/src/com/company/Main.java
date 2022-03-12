package com.company;

public class Main {

    public static void main(String[] args) {

        Network network = new Network();

        // A
        Computer cA = new Computer("Computer A");
        cA.setAddress("159");
        cA.setStorageCapacity(456);
        network.addNode(cA);
        cA.printf();

        Router rA = new Router("Router A");
        rA.setAddress("789");
        network.addNode(rA);
        rA.printf();

        Switch sA = new Switch("Switch A");
        network.addNode(sA);
        System.out.println(sA);

        // B
        Computer cB = new Computer("Computer B");
        cB.setStorageCapacity(41);
        cB.setAddress("789");
        network.addNode(cB);

        Router rB = new Router("Router B");
        rB.setAddress("357");
        network.addNode(rB);

        Switch sB = new Switch("Switch B");
        network.addNode(sB);

        System.out.println(network);
    }
}
