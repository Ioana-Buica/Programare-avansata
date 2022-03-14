package com.company;

import java.util.Map;

public class Router extends Node implements Identifiable {
    private String address;

    // constructors
    public Router() {
    }
    public Router(String name) {
        super(name);
        this.address = this.address;
    }
    public Router(String name, String address) {
        super(name);
        this.address = address;
    }
    public Router(Map<Node, Integer> cost, String name, String address) {
        super(cost, name);
        this.address = address;
    }
    public Router(Map<Node, Integer> cost) {
        super(cost);
    }
    public Router(Map<Node, Integer> cost, String address) {
        super(cost);
        this.address = address;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void printf() {
        System.out.println("Node{name='" + this.name + "',ip='" + this.address + "'}");
    }
}
