package com.company;

public class Main {

    public static void main(String[] args) {
        Network network = new Network();

        // create and add the nodes in the network
        Computer cA = new Computer("Computer A");
        cA.setAddress("959");
        cA.setStorageCapacity(1);
        network.addNode(cA);

        Router rA = new Router("Router A");
        rA.setAddress("789");
        network.addNode(rA);

        Switch sA = new Switch("Switch A");
        network.addNode(sA);

        Computer cB = new Computer("Computer B");
        cB.setStorageCapacity(41);
        cB.setAddress("789");
        network.addNode(cB);

        Router rB = new Router("Router B");
        rB.setAddress("357");
        network.addNode(rB);

        Switch sB = new Switch("Switch B");
        network.addNode(sB);

        // add the cost
        cA.setCost(rA,10);
        cA.setCost(sA,50);
        rA.setCost(sA,20);
        rA.setCost(sB,20);
        rA.setCost(rB,10);
        sA.setCost(sB,20);
        sB.setCost(rB,30);
        sB.setCost(cB,10);
        rB.setCost(cB,20);

        System.out.println(network);
        //System.out.println(cA.getStorageCapacityInOtherUnits());
        //network.allTheShortestTimesFromAnIdentifiableToAnother();
    }
}
