package com.company;

public class Main {

    public static void main(String[] args) {

        Network network = new Network();

        // A
        Computer cA = new Computer("Computer A");
        cA.identifiedByIps(78);
        cA.storeData(753);
        cA.printf();
        network.setNode(cA);

        Switch sA = new Switch("Switch A");
        network.setNode(sA);

        Router rA = new Router("Router A");
        rA.identifiedByIps(89);
        rA.printf();
        network.setNode(rA);

        // B
        Computer cB = new Computer("Computer B");
        network.setNode(cB);

        Router rB = new Router("Router B");
        network.setNode(rB);

        Switch sB = new Switch("Switch B");
        network.setNode(sB);

        System.out.println(network);
        
        network.sort();
        System.out.println(network);

    }
}
